package github.romulomotadev.msorderservice.repository;

import github.romulomotadev.msorderservice.entities.Order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    //BUSCA TODAS ORDENS PELO STATUS
    @Query(nativeQuery = true,
            value = "SELECT * " +
                    "FROM TB_ORDERS " +
                    "WHERE UPPER(TB_ORDERS.REQUEST_STATUS) LIKE UPPER('%' || :status || '%')",
            countQuery = "SELECT COUNT(*) " +
                    "FROM TB_ORDERS " +
                    "WHERE UPPER(TB_ORDERS.REQUEST_STATUS) LIKE UPPER('%' || :status || '%')")
    Page<Order> searchByStatus(String status, Pageable pageable);

    // BUSCA ORDEM PELO NOME DO CLIENTE IGNORANDO MAIUSCULAS E MINUSCULAS
    @Query(nativeQuery = true,
            value = "SELECT * " +
                    "FROM TB_ORDERS " +
                    "WHERE UPPER(TB_ORDERS.CLIENT_NAME) LIKE UPPER('%' || :nameClient || '%')",
            countQuery = "SELECT COUNT(*) " +
                    "FROM TB_ORDERS " +
                    "WHERE UPPER(TB_ORDERS.CLIENT_NAME) LIKE UPPER('%' || :nameClient || '%')")
    Page<Order> searchByClient(String nameClient, Pageable pageable);
}
