package com.nt.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.Entity.Customer;
import com.nt.Repositary.CustomerRepo;
import com.nt.exception.CustomerNotFoundException;
import com.nt.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
	@Autowired
	CustomerRepo customerrepo;

	@Override
	public Customer saveCustomer(Customer customer) {
		return customerrepo.save(customer);
	}

	@Override
	public Customer updateCustomer(Customer customer) {
		Customer customer1 = customerrepo.save(customer);
		return customer1;
	}

	@Override
	public Customer getCustomer(Long id) {
		Optional<Customer> byId = customerrepo.findById(id);
		if(!byId.isPresent()) {
			throw new CustomerNotFoundException("customer id not found :"+id);
			//throw new BookIdNotFoundException("Book id not found :"+id);
			//throw new InternalServerException("Internal server error");
			
		}
		return byId.get();
	}

	@Override
	public Customer saveOrUpdate(Customer customer) {
		if(customer.getId()==null) {
			 customerrepo.save(customer);
		}else {
			Optional<Customer> byId = customerrepo.findById(customer.getId());
			if(byId.isPresent()) {
		  Customer existData=byId.get();	
		  existData.setName(customer.getName());
		  existData.setEmail(customer.getEmail());
		  customerrepo.save(existData);
		  }else {
			  throw  new RuntimeException("Customer NOT found");
		  }
		}
		return customer;
	}

	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> list = customerrepo.findAll();
		return list;
	}

	@Override
	public List<Customer> getAllCustomerWithPagination(int size, int page, String sortField, String sortedOrder) {
		Sort sort = sortedOrder.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
		Pageable pageable=PageRequest.of(page, size, sort);  //PageRequest is used by Spring Data JPA to fetch paginated results from the database.
		return customerrepo.findAll(pageable).getContent();
	}
	
	
	
	
	

}