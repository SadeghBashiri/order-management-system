package org.order.repositories.impl;

import jakarta.persistence.EntityManagerFactory;
import org.order.base.repositories.Impl.BaseRepositoryImpl;
import org.order.domains.OrderItem;
import org.order.repositories.OrderItemRepository;

public class OrderItemRepositoryImpl extends BaseRepositoryImpl<OrderItem, Long> implements OrderItemRepository {
    public OrderItemRepositoryImpl(EntityManagerFactory emf) {
        super(emf);
    }
}
