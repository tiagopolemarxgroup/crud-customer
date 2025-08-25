package br.com.api.crudcustomer.service;

import br.com.api.crudcustomer.mapper.Mapper;
import br.com.api.crudcustomer.dtos.request.CustomerRequest;
import br.com.api.crudcustomer.dtos.response.CustomerResponse;
import br.com.api.crudcustomer.persistence.entity.Customer;
import br.com.api.crudcustomer.persistence.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerServiceImpl.class);
    @Autowired
    private Mapper<CustomerRequest, Customer> requestMapper;
    @Autowired
    private Mapper<Customer, CustomerResponse> responseMapper;
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public CustomerResponse create(CustomerRequest customerRequest) {
        LOGGER.info("Create Customer");
        Assert.notNull(customerRequest, "request invalid");
        Customer customer = requestMapper.map(customerRequest);
        return customerRepository.saveAndFlush(customer).map((Customer x) -> this.responseMapper.map(x));
    }

    @Override
    public Page<CustomerResponse> findAll(Pageable pageable) {
        LOGGER.info("Buscando todos os registros");
        Assert.notNull(pageable, "Página inválida");
        return customerRepository.findAll(pageable).map((Customer x) -> this.responseMapper.map(x));
    }

    @Override
    public Optional<CustomerResponse> get(Long id) {
        LOGGER.info("Buscando Customer por ID {}", id);
        Assert.notNull(id, "id invalido");
        return customerRepository.findById(id).map(this.responseMapper::map);
    }

    @Override
    public Optional<CustomerResponse> update(Long id, CustomerRequest customerRequest) {
        LOGGER.info("Atualizando Customer {}", customerRequest);
        Assert.notNull(id, "ID inválido");

        Customer customerUpdate = this.requestMapper.map(customerRequest);
        return customerRepository.findById(id)
                .map(customer -> {
                    customer.setName(customerUpdate.getName());
                    customer.setDocument(customerUpdate.getDocument());
                    return this.responseMapper.map(customerRepository.saveAndFlush(customer));
                });

    }

    @Override
    public boolean delete(Long id) {
        LOGGER.info("Removendo registro {}", id);
        Assert.notNull(id, "id invalido");

        try {
            customerRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            LOGGER.warn("Erro ao remover registro {}", id, e);
        }
    return false;
    }
}
