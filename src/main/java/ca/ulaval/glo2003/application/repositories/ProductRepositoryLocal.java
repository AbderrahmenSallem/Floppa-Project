package ca.ulaval.glo2003.application.repositories;

import ca.ulaval.glo2003.entities.Product;

import java.util.*;

public class ProductRepositoryLocal implements IProductRepository {
  private static final Map<String, Product> products = new HashMap<>();

  @Override
  public void saveProduct(Product product) {
    products.put(product.getId(), product);
  }

  @Override
  public Optional<Product> findPorductById(String id) {
    return Optional.ofNullable(products.get(id));
  }
}