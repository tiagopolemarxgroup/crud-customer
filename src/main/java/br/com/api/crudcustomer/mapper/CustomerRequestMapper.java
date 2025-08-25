package br.com.api.crudcustomer.mapper;

import br.com.api.crudcustomer.dtos.request.CustomerRequest;
import br.com.api.crudcustomer.persistence.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerRequestMapper implements Mapper<CustomerRequest, Customer> {
    @Override
    public Customer map(CustomerRequest input) {
        if(input == null){
            return null;
        }
        Customer customer = new Customer();
        customer.setName(input.getName());
        customer.setDocument(input.getDocument());
        return customer;
    }
}
