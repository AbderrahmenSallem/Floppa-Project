package ca.ulaval.glo2003.entities;

import java.util.List;

public interface ProductRepository {
  void createProduct(Product product);

  boolean productExists(String id);

  List<Product> getProducts(String sellerId);

  List<Product> getProducts();

  Product getProduct(String id);

  void sellProduct(String id);

  Boolean productAvailableForSale(String productId);
}
