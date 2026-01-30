package ca.ulaval.glo2003.entities;

import ca.ulaval.glo2003.entities.exceptions.*;

public class ProductFactory {

  public static Product createProduct(
      String title, String description, double price, ProductCategory category, String sellerId) {
    return new Product(title, description, price, category, IdGenerator.generateGuid(), sellerId);
  }
}
