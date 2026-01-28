package ca.ulaval.glo2003.entities;

import ca.ulaval.glo2003.entities.exceptions.*;

public class ProductFactory {

  public static Product createProduct(
      String title, String description, double price, ProductCategory category) {
    // Create a new Product with a generated unique ID
    return new Product(title, description, price, category, IdGenerator.generateUniqueId());
  }
}
