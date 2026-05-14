package com.example.case6customerapi.controller;

import com.example.case6customerapi.service.CustomerService;
import com.example.case6customerapi.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Integer id) {
        try {
            Optional<Customer> optionalCustomer = customerService.getCustomerById(id);

            if (optionalCustomer.isPresent()) {
                return ResponseEntity.ok(optionalCustomer.get());
            } else {
                return ResponseEntity.status(404).body(Collections.singletonMap("error",
                        "Customer with ID " + id + " not found")
                );
            }

        } catch (DataAccessException e) {
            String dbErrorMessage = e.getMostSpecificCause().getMessage();
            return ResponseEntity.status(500).body(Collections.singletonMap("database_error", dbErrorMessage));
        }
    }
}
