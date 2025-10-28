package org.order.repositories.impl;

import jakarta.persistence.EntityManagerFactory;
import org.order.base.repositories.Impl.BaseRepositoryImpl;
import org.order.domains.Order;
import org.order.repositories.OrderRepository;

public class OrderRepositoryImpl extends BaseRepositoryImpl<Order, Long> implements OrderRepository {
    public OrderRepositoryImpl(EntityManagerFactory emf) {
        super(emf);
    }
}
