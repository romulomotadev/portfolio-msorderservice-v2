package github.romulomotadev.msclients.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import github.romulomotadev.msclients.config.KeycloakJwtConverter;
import github.romulomotadev.msclients.dto.ClientDto;
import github.romulomotadev.msclients.entities.Client;
import github.romulomotadev.msclients.factory.ClientFactory;
import github.romulomotadev.msclients.repository.ClientRepository;
import github.romulomotadev.msclients.service.ClientService;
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
public class ClientIntegrationTests {

    //================== DEPENDÊNCIAS ==================

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ClientService clientService;
    @MockitoBean
    private KeycloakJwtConverter keycloakJwtConverter;

    /* Necessario, pois as configurações de segurança estão exclusivamente nos
    profiles dev e prod. Consequentemente, o profile test não possui as propriedades
    necessárias para a criação automática do JwtDecoder */
    @MockitoBean
    private JwtDecoder jwtDecoder;

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;


    //================== ATRIBUTOS ==================

    private ClientDto clientDto;
    private String jsonBody;

    //================== INICIALIZAÇÃO ==================

    @BeforeEach
    void setUp() throws JsonProcessingException {

        //Factory
        Client client = ClientFactory.createClient();
        clientDto = new ClientDto(client);
        clientDto.setId(null);
        clientDto.getPerson().setId(null);

        //Corpo da requisição
        jsonBody = objectMapper.writeValueAsString(clientDto);
    }

    // ================= POST =================

    @Test
    @DisplayName("Save deve persistir cliente")
    void saveClientShouldPersistClient() throws Exception {

        // EXECUTAR
        ResultActions resultActions =
                mockMvc.perform(post("/clients")
                        .with(jwt().authorities(
                                new SimpleGrantedAuthority("CLIENT_WRITE")
                        ))
                        .content(jsonBody)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON));

        // VALIDAÇÃO - RESPOSTA HTTP
        resultActions.andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value(clientDto.getName()))
                .andExpect(jsonPath("$.email").value(clientDto.getEmail()));

        // VALIDAÇÃO - PERSISTÊNCIA
        Assertions.assertTrue(
                clientRepository.existsByEmail(clientDto.getEmail()));
    }


    // ================= GET =================

    //BUSCA POR DOCUMENTO
    @Test
    @DisplayName("Busca por documento deve retornar cliente persistente")
    void findByDocumentShouldReturnPersistedClient() throws Exception {

        //PREPARAÇÃO
        ClientDto saveDTO = clientService.save(clientDto);

        //EXECUTA - CHAMADA DO ENDPOINT
        ResultActions resultActions =
                mockMvc.perform(get("/clients/document")
                        .param("document", clientDto.getPerson().getDocument())
                        .with(jwt().authorities(
                                new SimpleGrantedAuthority("CLIENT_READ")
                        ))
                        .accept(MediaType.APPLICATION_JSON));

        //VALIDAÇÃO - DADOS ESPERADOS JASON
        resultActions.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saveDTO.getId()))
                .andExpect(jsonPath("$.name").value(clientDto.getName()))
                .andExpect(jsonPath("$.email").value(clientDto.getEmail()))
                .andExpect(jsonPath("$.person.document").value(clientDto.getPerson().getDocument()));
    }
}