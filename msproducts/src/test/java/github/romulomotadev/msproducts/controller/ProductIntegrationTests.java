package github.romulomotadev.msproducts.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import github.romulomotadev.msproducts.config.KeycloakJwtConverter;
import github.romulomotadev.msproducts.dto.ProductDto;
import github.romulomotadev.msproducts.dto.ProductMinDto;
import github.romulomotadev.msproducts.entities.Category;
import github.romulomotadev.msproducts.entities.Product;
import github.romulomotadev.msproducts.factory.ProductFactory;
import github.romulomotadev.msproducts.repository.CategoryRepository;
import github.romulomotadev.msproducts.repository.ProductRepository;
import github.romulomotadev.msproducts.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.oauth2.jwt.JwtDecoder;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
public class ProductIntegrationTests {

    //================== DEPENDÊNCIAS ==================

    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    /* Necessario, pois as configurações de segurança estão exclusivamente nos
    profiles dev e prod. Consequentemente, o profile test não possui as propriedades
    necessárias para a criação automática do JwtDecoder */
    @MockitoBean
    private JwtDecoder jwtDecoder;

    @MockitoBean
    private KeycloakJwtConverter keycloakJwtConverter;

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    //================== ATRIBUTOS ==================

    private ProductDto productDto;
    private ProductMinDto productMinDto;
    private String jsonBody;


    //================== INICIALIZAÇÃO ==================

    @BeforeEach
    public void setup() throws JsonProcessingException {

        // FACTORY
        Product product = ProductFactory.createdProduct();

        // PREPARAÇÃO DOS IDs
        product.setId(null);
        product.getCategory().setId(null);
        product.getStock().setId(null);

        // PERSISTE A CATEGORIA
        Category savedCategory = categoryRepository
                .save(product.getCategory());

        // ASSOCIA A CATEGORIA PERSISTIDA AO PRODUTO
        product.setCategory(savedCategory);

        // DTOs
        productDto = new ProductDto(product);
        productMinDto = new ProductMinDto(product);

        // CORPO DA REQUISIÇÃO
        jsonBody = objectMapper.writeValueAsString(productMinDto);
    }

    //================== GET ==================

    //BUSCA PRODUTOS POR NOME
    @Test
    @DisplayName("Busca produtos por nome deve retorna Page de produtos DTO")
    void searchProductByNameShouldReturnPageOfProductsDTO() throws Exception {

        //PREPARAÇÃO
        ProductDto saveDTO = productService.save(productMinDto);

        //EXECUTA - CHAMADA DO ENDPOINT
        ResultActions resultActions =
                mockMvc.perform(get("/products/search")
                        .param("name", productDto.getName())
                        .with(jwt().authorities(
                                new SimpleGrantedAuthority("PRODUCT_READ")
                        ))
                        .accept(MediaType.APPLICATION_JSON));

        //VALIDAÇÃO - DADOS ESPERADOS JSON
        resultActions.andExpect(status().isOk()).andExpect(jsonPath("$.content[0].id").value(saveDTO.getId()))
                .andExpect(jsonPath("$.content[0].name").value(saveDTO.getName()));
    }


    // ================= POST =================

    @Test
    @DisplayName("Criar produto deve persistir produto")
    void createProductShouldPersistProduct() throws Exception {

        //EXECUTA - CHAMADA DO ENDPOINT
        ResultActions resultActions =
                mockMvc.perform(post("/products")
                        .with(jwt().authorities(

                                new SimpleGrantedAuthority("PRODUCT_WRITE")
                        ))
                        .content(jsonBody)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON));

        //VALIDAÇÃO - DADOS ESPERADOS JSON
        resultActions.andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value(productDto.getName()));

        // VALIDAÇÃO - PERSISTÊNCIA
        Assertions.assertTrue(
                productRepository.existsByName(productDto.getName()));

    }

}
