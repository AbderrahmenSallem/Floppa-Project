package ca.ulaval.glo2003.application.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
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

  private OfferDto offerDto;
  private Product mockProduct;

  @BeforeEach
  void setUp() {
    offerDto = new OfferDto();
    offerDto.productId = PRODUCT_ID;
    offerDto.buyer = BUYER_ID;
  }

  private void givenProductRepositoryReturnsProductWithPrice(double price) {
    Product mockProduct = mock(Product.class);
    when(mockProduct.getPrice()).thenReturn(price);
    when(productRepository.getProduct(PRODUCT_ID)).thenReturn(mockProduct);
  }

  @Test
  void givenAmountAbovePriceAndValidMessage_whenEnsureValidOfferParams_thenDoesNotThrow() {
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    offerDto.amount = AMOUNT_ABOVE_PRICE;
    offerDto.message = VALID_MESSAGE;

    assertDoesNotThrow(() -> offerValidator.ensureValidOfferParams(offerDto));
  }

  @Test
  void
      givenAmountEqualToProductPrice_whenEnsureValidOfferParams_thenThrowsInvalidOfferAmountException() {
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    offerDto.amount = AMOUNT_EQUAL_TO_PRICE;
    offerDto.message = VALID_MESSAGE;

    assertThrows(
        InvalidOfferAmountException.class, () -> offerValidator.ensureValidOfferParams(offerDto));
  }

  @Test
  void
      givenAmountBelowProductPrice_whenEnsureValidOfferParams_thenThrowsInvalidOfferAmountException() {
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    offerDto.amount = AMOUNT_BELOW_PRICE;
    offerDto.message = VALID_MESSAGE;

    assertThrows(
        InvalidOfferAmountException.class, () -> offerValidator.ensureValidOfferParams(offerDto));
  }

  @Test
  void givenMessageTooShort_whenEnsureValidOfferParams_thenThrowsInvalidMessageLengthException() {
    givenProductRepositoryReturnsProductWithPrice(PRODUCT_PRICE);
    offerDto.amount = AMOUNT_ABOVE_PRICE;
    offerDto.message = SHORT_MESSAGE;

    assertThrows(
        InvalidMessageLengthException.class, () -> offerValidator.ensureValidOfferParams(offerDto));
  }

  @Test
  void givenBuyerWithNoExistingOffer_whenEnsureBuyerHasNoOfferOnProduct_thenDoesNotThrow() {
    when(offerRepository.offerFromBuyerForPorductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(false);

    assertDoesNotThrow(() -> offerValidator.ensureBuyerHasNoOfferOnProduct(offerDto));
  }

  @Test
  void
      givenBuyerWithExistingOffer_whenEnsureBuyerHasNoOfferOnProduct_thenThrowsBuyerOfferOnProductAlreadyExistsException() {
    when(offerRepository.offerFromBuyerForPorductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(true);

    assertThrows(
        BuyerOfferOnProductAlreadyExistsException.class,
        () -> offerValidator.ensureBuyerHasNoOfferOnProduct(offerDto));
  }

  @Test
  void givenBuyerWithExistingOffer_whenEnsureBuyerHasOfferOnProduct_thenDoesNotThrow() {
    when(offerRepository.offerFromBuyerForPorductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(true);

    assertDoesNotThrow(() -> offerValidator.ensureBuyerHasOfferOnProduct(BUYER_ID, PRODUCT_ID));
  }

  @Test
  void
      givenBuyerWithNoExistingOffer_whenEnsureBuyerHasOfferOnProduct_thenThrowsNoOfferOnProductByBuyerException() {
    when(offerRepository.offerFromBuyerForPorductIdExists(BUYER_ID, PRODUCT_ID)).thenReturn(false);

    assertThrows(
        NoOfferOnProductByBuyerException.class,
        () -> offerValidator.ensureBuyerHasOfferOnProduct(BUYER_ID, PRODUCT_ID));
  }
}
