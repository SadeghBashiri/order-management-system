package org.order;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.order.domains.Customer;
import org.order.repositories.CustomerRepository;
import org.order.repositories.impl.CustomerRepositoryImpl;
import org.order.services.CustomerService;
import org.order.services.impl.CustomerServiceImpl;

import java.util.Optional;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");

//        Customer customer = new Customer();
//        customer.setName("customer 1");
//        customer.setEmail("sample@gmail.com");
//
        CustomerRepository  customerRepository = new CustomerRepositoryImpl(emf);
        CustomerService customerService = new CustomerServiceImpl(customerRepository);
//        customerService.saveOne(customer);
//
//        customerService.findAll(Customer.class).forEach(System.out::println);
//        Optional<Customer> customer = customerService.findById(Customer.class, 1L);
//        System.out.println(customer.get());
    }
}
