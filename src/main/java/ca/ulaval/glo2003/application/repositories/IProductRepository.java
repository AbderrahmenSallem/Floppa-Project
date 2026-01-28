package ca.ulaval.glo2003.application.repositories;

import ca.ulaval.glo2003.entities.Product;

import java.util.Optional;

public interface IProductRepository {
  public void saveProduct(Product product);

  public Optional<Product> findPorductById(String id);
}