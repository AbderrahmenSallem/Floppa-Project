package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OfferServiceImplTest {

  @Mock private OfferRepository repository;
  @Mock private ProductRepository productRepository;
  @Mock private ProductValidator productValidator;
  @Mock private OfferValidator offerValidator;
  @Mock private SellerValidator sellerValidator;

  @InjectMocks private OfferServiceImpl service;

  @Test
  void givenValidOffer_whenCreatingOffer_thenRepositoryCreateIsCalled() {
    // Arrange
    Offer offer = validOffer();

    // Act
    service.createOffer(offer);

    // Assert
    verify(repository).createOffer(any());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenProductIdIsSet() {
    // Arrange
    Offer offer = validOffer();

    // Act
    Offer result = service.createOffer(offer);

    // Assert
    assertThat(result.getProductId()).isEqualTo(offer.getProductId());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenBuyerIsSet() {
    // Arrange
    Offer offer = validOffer();

    // Act
    Offer result = service.createOffer(offer);

    // Assert
    assertThat(result.getBuyer()).isEqualTo(offer.getBuyer());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenMessageIsSet() {
    // Arrange
    Offer offer = validOffer();

    // Act
    Offer result = service.createOffer(offer);

    // Assert
    assertThat(result.getMessage()).isEqualTo(offer.getMessage());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenAmountIsSet() {
    // Arrange
    Offer offer = validOffer();

    // Act
    Offer result = service.createOffer(offer);

    // Assert
    assertThat(result.getAmount()).isEqualTo(offer.getAmount());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenCreatedAtIsSet() {
    // Arrange
    Offer offer = validOffer();

    // Act
    Offer result = service.createOffer(offer);

    // Assert
    assertThat(result.getCreatedAt()).isNotNull();
  }

  @Test
  void givenNonExistingProduct_whenCreatingOffer_thenThrowProductNotFoundException() {
    // Arrange
    Offer offer = validOffer();
    doThrow(new ProductNotFoundException(""))
        .when(productValidator)
        .ensureProductExists(offer.getProductId());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(offer))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void
      givenAmountLowerOrEqualToProductPrice_whenCreatingOffer_thenThrowInvalidOfferAmountException() {
    // Arrange
    Offer offer =
        new Offer(
            "product-123",
            "buyer-123",
            "I can pay today and pick this product up immediately after your confirmation.",
            100.0);
    doThrow(new InvalidOfferAmountException("")).when(offerValidator).ensureValidOfferParams(any());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(offer))
        .isInstanceOf(InvalidOfferAmountException.class);
  }

  @Test
  void
      givenMessageShorterThanFiftyCharacters_whenCreatingOffer_thenThrowInvalidMessageLengthException() {
    // Arrange
    Offer offer = new Offer("product-123", "buyer-123", "too short", 150.0);
    doThrow(new InvalidMessageLengthException(""))
        .when(offerValidator)
        .ensureValidOfferParams(any());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(offer))
        .isInstanceOf(InvalidMessageLengthException.class);
  }

  @Test
  void givenBuyerAlreadyHasOfferOnProduct_whenCreatingOffer_thenThrowAlreadyExistsException() {
    // Arrange
    Offer offer = validOffer();
    doThrow(new BuyerOfferOnProductAlreadyExistsException(""))
        .when(offerValidator)
        .ensureBuyerHasNoOfferOnProduct(any());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(offer))
        .isInstanceOf(BuyerOfferOnProductAlreadyExistsException.class);
  }

  @Test
  void givenSoldProduct_whenCreatingOffer_thenThrowProductAlreadySoldException() {
    // Arrange
    Offer offer = validOffer();
    doThrow(new ProductAlreadySoldException(""))
        .when(productValidator)
        .ensureProductNotSold(offer.getProductId());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(offer))
        .isInstanceOf(ProductAlreadySoldException.class);
  }

  @Test
  void givenValidSellRequest_whenAcceptingOffer_thenOfferIsAcceptedAndProductIsMarkedSold() {
    // Arrange
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";

    // Act
    service.acceptOffer(sellerId, productId, buyer);

    // Assert
    verify(repository).acceptOfferForProduct(buyer, productId);
    verify(productRepository).sellProduct(productId);
  }

  @Test
  void givenNonExistingProduct_whenAcceptingOffer_thenThrowProductNotFoundException() {
    // Arrange
    String sellerId = "seller-123";
    String productId = "missing-product";
    String buyer = "buyer-123";
    doThrow(new ProductNotFoundException("")).when(productValidator).ensureProductExists(any());

    // Act & Assert
    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenNonExistingSeller_whenAcceptingOffer_thenThrowSellerNotFoundException() {
    // Arrange
    String sellerId = "missing-seller";
    String productId = "product-123";
    String buyer = "buyer-123";
    doThrow(new SellerNotFoundException("")).when(sellerValidator).ensureSellerExists(sellerId);

    // Act & Assert
    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void givenSoldProduct_whenAcceptingOffer_thenThrowProductAlreadySoldException() {
    // Arrange
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";
    doThrow(new ProductAlreadySoldException("")).when(productValidator).ensureProductNotSold(any());

    // Act & Assert
    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(ProductAlreadySoldException.class);
  }

  @Test
  void givenNoOfferForBuyer_whenAcceptingOffer_thenThrowNoOfferOnProductByBuyerException() {
    // Arrange
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";
    doThrow(new NoOfferOnProductByBuyerException(""))
        .when(offerValidator)
        .ensureBuyerHasOfferOnProduct(any(), any());

    // Act & Assert
    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(NoOfferOnProductByBuyerException.class);
  }

  private Offer validOffer() {
    return new Offer(
        "product-123",
        "buyer-123",
        "I can pay today and pick this product up immediately after your confirmation.",
        150.0);
  }
}
