package org.example.testtask.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.testtask.dto.SearchRequest;
import org.example.testtask.entity.Client;
import org.example.testtask.entity.Company;
import org.example.testtask.repository.CustomerRepository;
import org.example.testtask.util.JwtUtil;
import org.example.testtask.util.PhoneUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final JwtUtil jwtUtil;
    private final PhoneUtils phoneUtils;

    public ResponseEntity<?> searchCustomers(String authHeader, SearchRequest searchRequest){

        String token = jwtUtil.extractTokenFromHeader(authHeader);
        if (token == null || !jwtUtil.validateToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Company company = jwtUtil.getCompany(token);

        String formattedPhone;
        try {
            formattedPhone = PhoneUtils.formatPhoneNumber(searchRequest.getSearch(), company.getPhoneMask());
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Некорректно введен номер, формат " + company.getPhoneMask());
            return ResponseEntity.badRequest().body(error);
        }

        Optional<Client> client = customerRepository.findByPhone(formattedPhone, company.getId());




    }

}
