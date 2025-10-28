package org.order.services.impl;

import org.order.base.services.Impl.BaseServiceImpl;
import org.order.domains.Order;
import org.order.repositories.OrderRepository;
import org.order.services.OrderService;

public class OrderServiceImpl extends BaseServiceImpl<Order, Long, OrderRepository> implements OrderService {
    public OrderServiceImpl(OrderRepository baseRepository) {
        super(baseRepository);
    }
}
