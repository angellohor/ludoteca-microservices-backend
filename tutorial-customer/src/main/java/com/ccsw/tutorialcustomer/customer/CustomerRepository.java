package com.ccsw.tutorialcustomer.customer;

import com.ccsw.tutorialcustomer.customer.model.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends CrudRepository<Customer, Long> {
    boolean existsByName(String name);
}
