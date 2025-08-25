package br.com.api.crudcustomer.mapper;

public interface Mapper<A, B> {
    B map(A input);
}
