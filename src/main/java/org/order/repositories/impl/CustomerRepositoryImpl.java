package org.order.repositories.impl;

import jakarta.persistence.EntityManagerFactory;
import org.order.base.repositories.Impl.BaseRepositoryImpl;
import org.order.domains.Customer;
import org.order.repositories.CustomerRepository;

public class CustomerRepositoryImpl extends BaseRepositoryImpl<Customer, Long> implements CustomerRepository {
    public CustomerRepositoryImpl(EntityManagerFactory emf) {
        super(emf);
    }
}
