package ca.ulaval.glo2003.application.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductValidatorTest {

  private static final String VALID_PRODUCT_ID = "product-123";
  private static final String UNKNOWN_PRODUCT_ID = "product-unknown";
  private static final double VALID_PRICE = 10.0;
  private static final double PRICE_BELOW_MINIMUM = 0.5;
  private static final double MINIMUM_PRICE = 1.0;

  @Mock private ProductRepository productRepository;

  @InjectMocks private ProductValidator productValidator;

  @Mock private SellerValidator sellerValidator;

  private ProductDto productDto;

  @BeforeEach
  void setUp() {
    productDto = new ProductDto();
  }

  @Test
  void givenPriceAtMinimum_whenEnsureValidPrice_thenDoesNotThrow() {
    productDto.price = MINIMUM_PRICE;

    assertDoesNotThrow(() -> productValidator.ensureValidPrice(productDto));
  }

  @Test
  void givenPriceAboveMinimum_whenEnsureValidPrice_thenDoesNotThrow() {
    productDto.price = VALID_PRICE;

    assertDoesNotThrow(() -> productValidator.ensureValidPrice(productDto));
  }

  @Test
  void givenPriceBelowMinimum_whenEnsureValidPrice_thenThrowsInvalidProductPriceException() {
    productDto.price = PRICE_BELOW_MINIMUM;

    assertThrows(
        InvalidProductPriceException.class, () -> productValidator.ensureValidPrice(productDto));
  }

  @Test
  void givenExistingProductId_whenEnsureProductExists_thenDoesNotThrow() {
    when(productRepository.productExists(VALID_PRODUCT_ID)).thenReturn(true);

    assertDoesNotThrow(() -> productValidator.ensureProductExists(VALID_PRODUCT_ID));
  }

  @Test
  void givenUnknownProductId_whenEnsureProductExists_thenThrowsProductNotFoundException() {
    when(productRepository.productExists(UNKNOWN_PRODUCT_ID)).thenReturn(false);

    assertThrows(
        ProductNotFoundException.class,
        () -> productValidator.ensureProductExists(UNKNOWN_PRODUCT_ID));
  }

  @Test
  void givenAvailableProduct_whenEnsureProductNotSold_thenDoesNotThrow() {
    when(productRepository.productAvailableForSale(VALID_PRODUCT_ID)).thenReturn(true);

    assertDoesNotThrow(() -> productValidator.ensureProductNotSold(VALID_PRODUCT_ID));
  }

  @Test
  void givenSoldProduct_whenEnsureProductNotSold_thenThrowsProductAlreadySoldException() {
    when(productRepository.productAvailableForSale(VALID_PRODUCT_ID)).thenReturn(false);

    assertThrows(
        ProductAlreadySoldException.class,
        () -> productValidator.ensureProductNotSold(VALID_PRODUCT_ID));
  }
}
