package com.nt.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nt.Entity.Customer;
@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {

}
