package com.pluralsight.NorthwindTradersSpringBoot.model;

import java.util.List;

public interface ProductDao {
    int add(Product product);
    List<Product> getAll();
}
