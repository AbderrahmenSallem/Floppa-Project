package ca.ulaval.glo2003.api.adapters;

import ca.ulaval.glo2003.entities.ProductCategory;

import jakarta.json.bind.adapter.JsonbAdapter;

public class ProductCategoryAdapter implements JsonbAdapter<ProductCategory, String> {

  @Override
  public String adaptToJson(ProductCategory obj) {
    return obj.name();
  }

  @Override
  public ProductCategory adaptFromJson(String value) {
    return ProductCategory.valueOf(value.toUpperCase());
  }
}
