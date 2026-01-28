package ca.ulaval.glo2003.application.repositories;

import ca.ulaval.glo2003.entities.Product;

import java.util.*;

public class ProductRepositoryLocal implements IProductRepository {
  private static final Map<String, Product> products = new HashMap<>();

  @Override
  public void createProduct(Product product) {
    products.put(product.getId(), product);
  }

  @Override
  public boolean productExists(String id) {
    return products.containsKey(id);
  }
}