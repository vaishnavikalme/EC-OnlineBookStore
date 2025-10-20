package com.nt.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Entity.Customer;
import com.nt.constant.constant;
import com.nt.exception.CustomerNotFoundException;
import com.nt.model.ResponseMessage;
import com.nt.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class CustomerController {
	private static final Logger Logger=LoggerFactory.getLogger(CustomerController.class);
@Autowired
CustomerService customerservice;


@Operation(summary = "Create User Register",description ="e commerce online books store register the users")
@ApiResponses({
	@ApiResponse(responseCode = "201",description = "user register successfully"),
     @ApiResponse(responseCode = "400",description = "user register failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
})
@PostMapping("/savecustomer")
public ResponseEntity<ResponseMessage> saveCustomer(@RequestBody Customer customer) {
	Logger.info("Customer controller later calling or started");
	try {
		//System.out.println(userRegister);
		if(customer.getEmail()==null ||customer.getEmail().isEmpty()||customer.getName()==null || customer.getName().isEmpty()) {
			Logger.debug("Received customerData:{}",customer);
			Logger.warn("Missing email and name:Bad reg data");
			return ResponseEntity.status(HttpURLConnection.HTTP_BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"customer registration failed"));
		}
			Customer saveCustomer = customerservice.saveCustomer(customer);
	if(saveCustomer!=null) {
		Logger.info("Message Return eco-system=\"BookStore_ONLINE_CUSTOMER_CREATION_SUCESS\".");
		return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer registration sucessfully",saveCustomer));
	}
else {
	Logger.info("Message Return eco-system=\"BookStore_ONLINE_CUSTOMER_CREATION_FAILED\".");
	Logger.info("customer controller layer calling completed");
	Logger.warn("customer Registration service return null:registeration failed");
	return ResponseEntity.status(HttpURLConnection.HTTP_BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"customer registration failed",saveCustomer));
}
	}catch(Exception e) {
		Logger.error("Customer registration creation process failed in BppkStore-DB .Exception"+e.getMessage());
	return ResponseEntity.status(HttpURLConnection.HTTP_INTERNAL_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"internal server error"));
	}
	}
@PutMapping("/updatecustomer")
public ResponseEntity<ResponseMessage> updateCustomer(@RequestBody Customer customer) {
	Logger.info("Customer controller later calling or started");
	try {
		//System.out.println(userRegister);
		if(customer.getEmail()==null ||customer.getEmail().isEmpty()||customer.getName()==null || customer.getName().isEmpty()) {
			Logger.debug("updatedd customerData:{}",customer);
			Logger.warn("Missing email and name:Bad reg data");
			return ResponseEntity.status(HttpURLConnection.HTTP_BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"customer update failed"));
		}
			Customer saveCustomer = customerservice.updateCustomer(customer);
	if(saveCustomer!=null) {
		Logger.info("Message Return eco-system=\"BookStore_ONLINE_CUSTOMER_UPDATION_SUCESS\".");
		return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer update sucessfully",saveCustomer));
	}
else {
	Logger.info("Message Return eco-system=\"BookStore_ONLINE_CUSTOMER_CREATION_FAILED\".");
	Logger.info("User controller layer calling completed");
	Logger.warn("User update service return null:updation failed");
	return ResponseEntity.status(HttpURLConnection.HTTP_BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"customer update failed",saveCustomer));
}
	}catch(Exception e) {
		Logger.error("Customer updation process failed in BppkStore-DB .Exception"+e.getMessage());
	return ResponseEntity.status(HttpURLConnection.HTTP_INTERNAL_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"internal server error"));
	}
}
@GetMapping("/getcustomer/{id}")
public ResponseEntity<ResponseMessage> retrieveCustomer(@PathVariable Long id){
	Logger.info("customer controller later calling or started");
	Customer customer2 = customerservice.getCustomer(id);
	try {
		if(customer2!=null) {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_RETRIEVE_SUCESS\".");
			return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer retrieved sucessfully",customer2));               
	}
		else {
					Logger.info("Message Return eco-system=\"BookStore_ONLINE_RETRIEVE_FAILED\".");
					Logger.warn("Customer update service return null:retrieve failed");
			return ResponseEntity.status(HttpURLConnection.HTTP_BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"customer retrieved failed"));
			
		}
	}catch(Exception e) {
		Logger.error("Customer retrieveing process failed in BppkStore-DB .Exception"+e.getMessage());
		return ResponseEntity.status(HttpURLConnection.HTTP_INTERNAL_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"internal server error"));
	}
	}
@PostMapping("/saveOrupdate")
public ResponseEntity<ResponseMessage> saveOrupdateCustomer(@RequestBody Customer customer) {
	Logger.info("customer controller later calling or started");
	try {
		if(customer.getId()==null){
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_CREATION_OR_UPDATION_SUCESS\".");
			Customer saveOrUpdate = customerservice.saveOrUpdate(customer);
			return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer save sucessfully",saveOrUpdate));
		}
		else {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_CREATION_OR_UPDATION_FAILED\".");
			Logger.info("Customer controller layer calling ended");
			Logger.warn("Customer create or update service return null:create or update failed");
			Customer saveOrUpdate = customerservice.saveOrUpdate(customer);
			return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer update sucessfully",saveOrUpdate));
		}
	}catch(Exception e) {
		Logger.error("Customer create or update process failed in BppkStore-DB .Exception"+e.getMessage());
		return ResponseEntity.status(HttpURLConnection.HTTP_INTERNAL_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"internal server error"));
	}
}
@GetMapping("/retrieveCustomer")
public ResponseEntity<ResponseMessage> retrieveCustomer() {
	Logger.info("customer controller later calling or started");
	List<Customer> allCustomer = customerservice.getAllCustomer();
	Logger.info("Customer controller layer calling ended");
	return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer save sucessfully", allCustomer));

}

@GetMapping("/getallcstomerswithpagination")
public ResponseEntity<ResponseMessage> retrieveCustomerWithPagination(@RequestParam int size,@RequestParam int page,@RequestParam String sortField,@RequestParam String sortedOrder) {
	Logger.info("customer controller later calling or started");
	List<Customer> customerWithPagination = customerservice.getAllCustomerWithPagination(size, page, sortField, sortedOrder);
	System.err.println(customerWithPagination);
	if(customerWithPagination!=null) {
		Logger.info("Message Return eco-system=\"BookStore_ONLINE_RETRIEVE_WITH_PAGINATION_SORTING_SUCESS\".");
	return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer getting sucessfully", customerWithPagination));
	}else {
		Logger.info("Message Return eco-system=\"BookStore_ONLINE_RETRIEVE_WITH_PAGINATION_SORTING_FAILED\".");
		Logger.info("Customer controller layer calling ended");
		Logger.warn("Customer retrieve service return null:retrieve failed");
	return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"customer retrieve failed sucessfully", customerWithPagination));
	}
}
}

