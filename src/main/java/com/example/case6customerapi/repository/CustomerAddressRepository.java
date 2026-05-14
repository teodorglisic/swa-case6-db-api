package com.example.case6customerapi.repository;

import com.example.case6customerapi.entity.CustomerAddress;
import com.example.case6customerapi.entity.CustomerAddressId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerAddressRepository extends JpaRepository<CustomerAddress, CustomerAddressId> {
}
