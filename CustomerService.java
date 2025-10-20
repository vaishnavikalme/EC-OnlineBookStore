package com.nt.service;

import java.util.List;

import com.nt.Entity.Customer;

public interface CustomerService {
Customer saveCustomer(Customer customer);

Customer updateCustomer(Customer customer);
Customer getCustomer(Long id);

Customer saveOrUpdate(Customer customer);
List<Customer> getAllCustomer();

List<Customer> getAllCustomerWithPagination(int size,int page,String sortField,String sortedOrder);
}
 