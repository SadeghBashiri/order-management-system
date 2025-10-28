package org.order.repositories.impl;

import jakarta.persistence.EntityManagerFactory;
import org.order.base.repositories.Impl.BaseRepositoryImpl;

import org.order.domains.Product;
import org.order.repositories.ProductRepository;

public class ProductRepositoryImpl extends BaseRepositoryImpl<Product, Long> implements ProductRepository {
    public ProductRepositoryImpl(EntityManagerFactory emf) {
        super(emf);
    }
}
