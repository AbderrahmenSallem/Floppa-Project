package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepositoryLocal implements ProductRepository {
  private final Map<String, Product> products = new HashMap<>();

  @Override
  public void createProduct(Product product) {
    products.put(product.getId(), product);
  }

  @Override
  public boolean productExists(String id) {
    return products.containsKey(id);
  }

  @Override
  public List<Product> getProducts(String sellerId) {
    return products.values().stream()
        .filter(product -> product.getSellerId().equals(sellerId))
        .toList();
  }

  @Override
  public List<Product> getProducts() {
    return products.values().stream().toList();
  }

  @Override
  public Product getProduct(String id) {
    return products.get(id);
  }

  @Override
  public void sellProduct(String id) {
    products.get(id).setSold(true);
  }

  @Override
  public Boolean productAvailableForSale(String productId) {
    return !products.get(productId).isSold();
  }
}
