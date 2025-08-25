package br.com.api.crudcustomer.mapper;

import br.com.api.crudcustomer.dtos.response.CustomerResponse;
import br.com.api.crudcustomer.persistence.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerResponseMappar implements Mapper<Customer, CustomerResponse> {
    @Override
    public CustomerResponse map(Customer input) {
        if (input == null) {
            return null;
        }
        CustomerResponse response = new CustomerResponse();
        response.setId(input.getId());
        response.setName(input.getName());
        response.setDocument(input.getDocument());
        return response;

    }
}
