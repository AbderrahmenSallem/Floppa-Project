package ca.ulaval.glo2003.application.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OfferValidatorTest {

  private static final String PRODUCT_ID = "product-123";
  private static final String BUYER_ID = "buyer-456";
  private static final double PRODUCT_PRICE = 100.0;
  private static final double AMOUNT_ABOVE_PRICE = 150.0;
  private static final double AMOUNT_EQUAL_TO_PRICE = 100.0;
  private static final double AMOUNT_BELOW_PRICE = 50.0;
  private static final String VALID_MESSAGE =
      "This is a valid offer message that is definitely longer than fifty characters.";
  private static final String SHORT_MESSAGE = "Too short.";

  @Mock private OfferRepository offerRepository;
  @Mock private ProductRepository productRepository;

  @InjectMocks private OfferValidator offerValidator;

  private void givenProductRepositoryReturnsProductWithPrice(double price) {
    Product mockProduct = mock(Product.class);
    when(mockProduct.getPrice()).thenReturn(price);
    when(productRepository.getProduct(PRODUCT_ID)).thenReturn(mockProduct);
  }

  @Test
  void givenAmountAbovePriceAndValidMessage_whenEnsureValidOfferParams_thenDoesNotThrow() {
    // Arrange
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, VALID_MESSAGE, AMOUNT_ABOVE_PRICE);

    // Act & Assert
    assertDoesNotThrow(() -> offerValidator.ensureValidOfferParams(offer));
  }

  @Test
  void
      givenAmountEqualToProductPrice_whenEnsureValidOfferParams_thenThrowsInvalidOfferAmountException() {
    // Arrange
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, VALID_MESSAGE, AMOUNT_EQUAL_TO_PRICE);

    // Act & Assert
    assertThrows(
        InvalidOfferAmountException.class, () -> offerValidator.ensureValidOfferParams(offer));
  }

  @Test
  void
      givenAmountBelowProductPrice_whenEnsureValidOfferParams_thenThrowsInvalidOfferAmountException() {
    // Arrange
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, VALID_MESSAGE, AMOUNT_BELOW_PRICE);

    // Act & Assert
    assertThrows(
        InvalidOfferAmountException.class, () -> offerValidator.ensureValidOfferParams(offer));
  }

  @Test
  void givenMessageTooShort_whenEnsureValidOfferParams_thenThrowsInvalidMessageLengthException() {
    // Arrange
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, SHORT_MESSAGE, AMOUNT_ABOVE_PRICE);

    // Act & Assert
    assertThrows(
        InvalidMessageLengthException.class, () -> offerValidator.ensureValidOfferParams(offer));
  }

  @Test
  void givenBuyerWithNoExistingOffer_whenEnsureBuyerHasNoOfferOnProduct_thenDoesNotThrow() {
    // Arrange
    when(offerRepository.offerFromBuyerForProductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(false);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, VALID_MESSAGE, AMOUNT_ABOVE_PRICE);

    // Act & Assert
    assertDoesNotThrow(() -> offerValidator.ensureBuyerHasNoOfferOnProduct(offer));
  }

  @Test
  void
      givenBuyerWithExistingOffer_whenEnsureBuyerHasNoOfferOnProduct_thenThrowsBuyerOfferOnProductAlreadyExistsException() {
    // Arrange
    when(offerRepository.offerFromBuyerForProductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(true);
    Offer offer = new Offer(PRODUCT_ID, BUYER_ID, VALID_MESSAGE, AMOUNT_ABOVE_PRICE);

    // Act & Assert
    assertThrows(
        BuyerOfferOnProductAlreadyExistsException.class,
        () -> offerValidator.ensureBuyerHasNoOfferOnProduct(offer));
  }

  @Test
  void givenBuyerWithExistingOffer_whenEnsureBuyerHasOfferOnProduct_thenDoesNotThrow() {
    // Arrange
    when(offerRepository.offerFromBuyerForProductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(true);

    // Act & Assert
    assertDoesNotThrow(() -> offerValidator.ensureBuyerHasOfferOnProduct(BUYER_ID, PRODUCT_ID));
  }

  @Test
  void
      givenBuyerWithNoExistingOffer_whenEnsureBuyerHasOfferOnProduct_thenThrowsNoOfferOnProductByBuyerException() {
    // Arrange
    when(offerRepository.offerFromBuyerForProductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(false);

    // Act & Assert
    assertThrows(
        NoOfferOnProductByBuyerException.class,
        () -> offerValidator.ensureBuyerHasOfferOnProduct(BUYER_ID, PRODUCT_ID));
  }
}
