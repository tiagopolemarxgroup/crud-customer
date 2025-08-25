package br.com.api.crudcustomer.service;

import br.com.api.crudcustomer.dtos.request.CustomerRequest;
import br.com.api.crudcustomer.dtos.response.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CustomerService {

    CustomerResponse create(CustomerRequest customerRequest);
    Page<CustomerResponse> findAll(Pageable pageable);
    Optional<CustomerResponse> get(Long id);
    Optional<CustomerResponse> update(Long id, CustomerRequest customerRequest);
    boolean delete(Long id);
}
