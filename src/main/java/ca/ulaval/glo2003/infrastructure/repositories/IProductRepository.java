package ca.ulaval.glo2003.infrastructure.repositories;

import ca.ulaval.glo2003.entities.Product;

import java.util.List;

public interface IProductRepository {
  public void createProduct(Product product);

  public boolean productExists(String id);

  public List<Product> getProducts(String sellerId);

  public List<Product> getProducts();

  public Product getProduct(String id);
}
