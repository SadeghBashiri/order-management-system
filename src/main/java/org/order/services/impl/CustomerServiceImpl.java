package org.order.services.impl;

import org.order.base.services.Impl.BaseServiceImpl;
import org.order.domains.Customer;
import org.order.repositories.CustomerRepository;
import org.order.services.CustomerService;

public class CustomerServiceImpl extends BaseServiceImpl<Customer, Long, CustomerRepository> implements CustomerService {
    public CustomerServiceImpl(CustomerRepository baseRepository) {
        super(baseRepository);
    }
}
