package org.example.testtask.controller;

import lombok.AllArgsConstructor;
import org.example.testtask.dto.SearchRequest;
import org.example.testtask.repository.CustomerRepository;
import org.example.testtask.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

//    @PostMapping
//    public ResponseEntity<?> searchCustomers(
//            @RequestHeader(value = "Authorization")
//            @RequestBody SearchRequest request
//            ) {
//
//    }

}
