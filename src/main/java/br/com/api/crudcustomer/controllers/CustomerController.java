package br.com.api.crudcustomer.controllers;

import br.com.api.crudcustomer.dtos.request.CustomerRequest;
import br.com.api.crudcustomer.dtos.response.CustomerResponse;
import br.com.api.crudcustomer.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/v1")
public class CustomerController {
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerController.class);
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@RequestBody CustomerRequest customerRequest) {
        LOGGER.info("Iniciando processo de cadastro de um cliente");
        return ResponseEntity.ok(customerService.create(customerRequest));
    }
    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> findAll(Pageable pageable) {
        LOGGER.info("Find all customers");
        return ResponseEntity.ok(customerService.findAll(pageable));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable Long id) {
        LOGGER.info("Buscando um registro pelo ID {}", id);
        Optional<CustomerResponse> customerResponse = customerService.get(id);
        return customerResponse.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable("id") Long id, @RequestBody CustomerRequest customerRequest) {
        LOGGER.info("Atualizando um cliente {}", id);
        Optional<CustomerResponse> update = customerService.update(id, customerRequest);
        return update.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        LOGGER.info("Deletando um cliente {}", id);
        if(customerService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
