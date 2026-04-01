package ca.ulaval.glo2003.application.assemblers;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.api.assemblers.ProductAssembler;
import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.Test;

class ProductAssemblerTest {

  private static final String TITLE = "Laptop";
  private static final String DESCRIPTION = "Gaming laptop";
  private static final double SUGGESTED_PRICE = 1500.0;
  private static final ProductCategory CATEGORY = ProductCategory.ELECTRONICS;
  private static final String SELLER_ID = "seller-id-123";

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenTitleIsMapped() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto.title).isEqualTo(TITLE);
  }

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenDtoIsNotNull() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto).isNotNull();
  }

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenDescriptionIsMapped() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto.description).isEqualTo(DESCRIPTION);
  }

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenCategoryIsMapped() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto.category).isEqualTo(CATEGORY);
  }

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenPriceIsMapped() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto.price).isEqualTo(SUGGESTED_PRICE);
  }

  @Test
  void givenCreateProductRequest_whenCreatingProductDto_thenSellerIdIsMapped() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = TITLE;
    request.description = DESCRIPTION;
    request.category = CATEGORY;
    request.suggestedPrice = SUGGESTED_PRICE;

    ProductDto dto = ProductAssembler.createProductDtoFromProductRequest(request, SELLER_ID);

    assertThat(dto.sellerId).isEqualTo(SELLER_ID);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenTitleIsMapped() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getTitle()).isEqualTo(TITLE);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenProductIsNotNull() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product).isNotNull();
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenDescriptionIsMapped() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getDescription()).isEqualTo(DESCRIPTION);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenCategoryIsMapped() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getCategory()).isEqualTo(CATEGORY);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenPriceIsMapped() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getPrice()).isEqualTo(SUGGESTED_PRICE);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenSellerIdIsMapped() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getSellerId()).isEqualTo(SELLER_ID);
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenIdIsGenerated() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getId()).isNotEmpty();
  }

  @Test
  void givenProductDto_whenCreatingProduct_thenCreatedAtIsSet() {
    ProductDto dto = new ProductDto();
    dto.title = TITLE;
    dto.description = DESCRIPTION;
    dto.category = CATEGORY;
    dto.price = SUGGESTED_PRICE;
    dto.sellerId = SELLER_ID;

    Product product = ProductAssembler.createProductFromProductDto(dto);

    assertThat(product.getCreatedAt()).isNotNull();
  }
}
