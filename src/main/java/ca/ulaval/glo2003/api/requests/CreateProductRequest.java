package ca.ulaval.glo2003.api.requests;

import ca.ulaval.glo2003.api.adapters.ProductCategoryAdapter;
import ca.ulaval.glo2003.entities.ProductCategory;

import jakarta.json.bind.annotation.JsonbTypeAdapter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateProductRequest {
  @NotBlank public String title;
  @NotBlank public String description;
  @NotNull public Double suggestedPrice;

  @JsonbTypeAdapter(ProductCategoryAdapter.class)
  @NotNull
  public ProductCategory category;
}
