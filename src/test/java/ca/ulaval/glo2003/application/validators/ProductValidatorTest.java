package ca.ulaval.glo2003.application.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotOwnedBySellerException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductValidatorTest {

  private static final String VALID_PRODUCT_ID = "product-123";
  private static final String UNKNOWN_PRODUCT_ID = "product-unknown";
  private static final String VALID_SELLER_ID = "seller-123";
  private static final String OTHER_SELLER_ID = "other-seller";
  private static final double VALID_PRICE = 10.0;
  private static final double PRICE_BELOW_MINIMUM = 0.5;
  private static final double MINIMUM_PRICE = 1.0;

  @Mock private ProductRepository productRepository;

  @InjectMocks private ProductValidator productValidator;

  @Mock private SellerValidator sellerValidator;

  @Test
  void givenPriceAtMinimum_whenEnsureValidPrice_thenDoesNotThrow() {
    // Arrange
    Product product =
        new Product("title", "desc", MINIMUM_PRICE, ProductCategory.ELECTRONICS, "id", "seller");

    // Act & Assert
    assertDoesNotThrow(() -> productValidator.ensureValidPrice(product));
  }

  @Test
  void givenPriceAboveMinimum_whenEnsureValidPrice_thenDoesNotThrow() {
    // Arrange
    Product product =
        new Product("title", "desc", VALID_PRICE, ProductCategory.ELECTRONICS, "id", "seller");

    // Act & Assert
    assertDoesNotThrow(() -> productValidator.ensureValidPrice(product));
  }

  @Test
  void givenPriceBelowMinimum_whenEnsureValidPrice_thenThrowsInvalidProductPriceException() {
    // Arrange
    Product product =
        new Product(
            "title", "desc", PRICE_BELOW_MINIMUM, ProductCategory.ELECTRONICS, "id", "seller");

    // Act & Assert
    assertThrows(
        InvalidProductPriceException.class, () -> productValidator.ensureValidPrice(product));
  }

  @Test
  void givenExistingProductId_whenEnsureProductExists_thenDoesNotThrow() {
    // Arrange
    when(productRepository.productExists(VALID_PRODUCT_ID)).thenReturn(true);

    // Act & Assert
    assertDoesNotThrow(() -> productValidator.ensureProductExists(VALID_PRODUCT_ID));
  }

  @Test
  void givenUnknownProductId_whenEnsureProductExists_thenThrowsProductNotFoundException() {
    // Arrange
    when(productRepository.productExists(UNKNOWN_PRODUCT_ID)).thenReturn(false);

    // Act & Assert
    assertThrows(
        ProductNotFoundException.class,
        () -> productValidator.ensureProductExists(UNKNOWN_PRODUCT_ID));
  }

  @Test
  void givenAvailableProduct_whenEnsureProductNotSold_thenDoesNotThrow() {
    // Arrange
    when(productRepository.productAvailableForSale(VALID_PRODUCT_ID)).thenReturn(true);

    // Act & Assert
    assertDoesNotThrow(() -> productValidator.ensureProductNotSold(VALID_PRODUCT_ID));
  }

  @Test
  void givenSoldProduct_whenEnsureProductNotSold_thenThrowsProductAlreadySoldException() {
    // Arrange
    when(productRepository.productAvailableForSale(VALID_PRODUCT_ID)).thenReturn(false);

    // Act & Assert
    assertThrows(
        ProductAlreadySoldException.class,
        () -> productValidator.ensureProductNotSold(VALID_PRODUCT_ID));
  }

  @Test
  void givenSellerOwnsProduct_whenEnsureSellerOwnsProduct_thenDoesNotThrow() {
    // Arrange
    Product product =
        new Product(
            "title", "desc", 10.0, ProductCategory.ELECTRONICS, VALID_PRODUCT_ID, VALID_SELLER_ID);
    when(productRepository.getProduct(VALID_PRODUCT_ID)).thenReturn(product);

    // Act & Assert
    assertDoesNotThrow(
        () -> productValidator.ensureSellerOwnsProduct(VALID_SELLER_ID, VALID_PRODUCT_ID));
  }

  @Test
  void
      givenSellerDoesNotOwnProduct_whenEnsureSellerOwnsProduct_thenThrowsProductNotOwnedBySellerException() {
    // Arrange
    Product product =
        new Product(
            "title", "desc", 10.0, ProductCategory.ELECTRONICS, VALID_PRODUCT_ID, OTHER_SELLER_ID);
    when(productRepository.getProduct(VALID_PRODUCT_ID)).thenReturn(product);

    // Act & Assert
    assertThrows(
        ProductNotOwnedBySellerException.class,
        () -> productValidator.ensureSellerOwnsProduct(VALID_SELLER_ID, VALID_PRODUCT_ID));
  }
}
