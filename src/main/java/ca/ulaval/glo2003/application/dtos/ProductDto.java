package ca.ulaval.glo2003.application.dtos;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

public class ProductDto {

  public String title;
  public String description;
  public double price;
  public ProductCategory category;

  // Optional: Constructor from Product (useful in some cases)
  public ProductDto() {
    // Default constructor
  }

  public ProductDto(Product product) {
    this.title = product.getTitle();
    this.description = product.getDescription();
    this.price = product.getPrice();
    this.category = product.getCategory();
  }
}