package ca.ulaval.glo2003.application.repositories;

import ca.ulaval.glo2003.entities.Product;

import java.util.Optional;

public interface IProductRepository {
  public void createProduct(Product product);

  public boolean productExists(String id);
}