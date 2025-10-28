package org.order.services.impl;

import org.order.base.services.Impl.BaseServiceImpl;
import org.order.domains.OrderItem;
import org.order.repositories.OrderItemRepository;
import org.order.services.OrderItemService;

public class OrderItemServiceImpl extends BaseServiceImpl<OrderItem, Long, OrderItemRepository> implements OrderItemService {
    public OrderItemServiceImpl(OrderItemRepository baseRepository) {
        super(baseRepository);
    }
}
