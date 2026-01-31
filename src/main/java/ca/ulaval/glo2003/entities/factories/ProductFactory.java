package ca.ulaval.glo2003.entities.factories;

import ca.ulaval.glo2003.entities.IdGenerator;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

public class ProductFactory {

  public static Product createProduct(
          String title, String description, double price, ProductCategory category, String sellerId) {
    return new Product(title, description, price, category, IdGenerator.generateGuid(), sellerId);
  }
}
