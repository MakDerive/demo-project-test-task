package org.example.testtask.repository;

import lombok.AllArgsConstructor;
import org.example.testtask.entity.Client;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class CustomerRepository {

    private final JdbcClient jdbcClient;

    public Optional<Client> findByPhone(String phone, int companyid) {
        String sql = "SELECT id fio phonemask  FROM clients WHERE phonemask = ? AND companyid = ?";
        return  jdbcClient.sql(sql)
                .param(phone)
                .param(companyid)
                .query(Client.class)
                .optional();
    }

}
