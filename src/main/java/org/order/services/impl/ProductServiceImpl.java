package org.order.services.impl;

import org.order.base.services.Impl.BaseServiceImpl;
import org.order.domains.Product;
import org.order.repositories.ProductRepository;
import org.order.services.ProductService;

public class ProductServiceImpl extends BaseServiceImpl<Product, Long, ProductRepository> implements ProductService {
    public ProductServiceImpl(ProductRepository baseRepository) {
        super(baseRepository);
    }
}
