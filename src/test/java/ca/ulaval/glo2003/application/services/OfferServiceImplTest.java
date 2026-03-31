package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OfferServiceImplTest {

  @Mock private OfferRepository repository;
  @Mock private ProductRepository productRepository;
  @Mock private SellerRepository sellerRepository;
  @Mock private ProductValidator productValidator;
  @Mock private OfferValidator offerValidator;
  @Mock private SellerValidator sellerValidator;

  @InjectMocks private OfferServiceImpl service;

  @Test
  void givenValidOffer_whenCreatingOffer_thenRepositoryCreateIsCalled() {
    OfferDto dto = validOfferDto();

    service.createOffer(dto);

    verify(repository).createOffer(any());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenProductIdIsSet() {
    OfferDto dto = validOfferDto();

    Offer result = service.createOffer(dto);

    assertThat(result.getProductId()).isEqualTo(dto.productId);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenBuyerIsSet() {
    OfferDto dto = validOfferDto();

    Offer result = service.createOffer(dto);

    assertThat(result.getBuyer()).isEqualTo(dto.buyer);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenMessageIsSet() {
    OfferDto dto = validOfferDto();

    Offer result = service.createOffer(dto);

    assertThat(result.getMessage()).isEqualTo(dto.message);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenAmountIsSet() {
    OfferDto dto = validOfferDto();

    Offer result = service.createOffer(dto);

    assertThat(result.getAmount()).isEqualTo(dto.amount);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenCreatedAtIsSet() {
    OfferDto dto = validOfferDto();

    Offer result = service.createOffer(dto);

    assertThat(result.getCreatedAt()).isNotNull();
  }

  @Test
  void givenNonExistingProduct_whenCreatingOffer_thenThrowProductNotFoundException() {
    OfferDto dto = validOfferDto();

    doThrow(new ProductNotFoundException(""))
        .when(productValidator)
        .ensureProductExists(dto.productId);

    assertThatThrownBy(() -> service.createOffer(dto)).isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void
      givenAmountLowerOrEqualToProductPrice_whenCreatingOffer_thenThrowInvalidOfferAmountException() {
    OfferDto dto = validOfferDto();
    dto.amount = 100.0;

    doThrow(new InvalidOfferAmountException("")).when(offerValidator).ensureValidOfferParams(dto);

    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(InvalidOfferAmountException.class);
  }

  @Test
  void
      givenMessageShorterThanFiftyCharacters_whenCreatingOffer_thenThrowInvalidMessageLengthException() {
    OfferDto dto = validOfferDto();
    dto.message = "too short";

    doThrow(new InvalidMessageLengthException("")).when(offerValidator).ensureValidOfferParams(dto);

    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(InvalidMessageLengthException.class);
  }

  @Test
  void givenBuyerAlreadyHasOfferOnProduct_whenCreatingOffer_thenThrowAlreadyExistsException() {
    OfferDto dto = validOfferDto();

    doThrow(new BuyerOfferOnProductAlreadyExistsException(""))
        .when(offerValidator)
        .ensureBuyerHasNoOfferOnProduct(dto);

    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(BuyerOfferOnProductAlreadyExistsException.class);
  }

  @Test
  void givenSoldProduct_whenCreatingOffer_thenThrowProductAlreadySoldException() {
    OfferDto dto = validOfferDto();

    doThrow(new ProductAlreadySoldException(""))
        .when(productValidator)
        .ensureProductNotSold(dto.productId);

    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(ProductAlreadySoldException.class);
  }

  @Test
  void givenValidSellRequest_whenAcceptingOffer_thenOfferIsAcceptedAndProductIsMarkedSold() {
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";

    service.acceptOffer(sellerId, productId, buyer);

    verify(repository).acceptOfferForProduct(buyer, productId);
    verify(productRepository).sellProduct(productId);
  }

  @Test
  void givenNonExistingProduct_whenAcceptingOffer_thenThrowProductNotFoundException() {
    String sellerId = "seller-123";
    String productId = "missing-product";
    String buyer = "buyer-123";

    doThrow(new ProductNotFoundException("")).when(productValidator).ensureProductExists(any());

    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenNonExistingSeller_whenAcceptingOffer_thenThrowSellerNotFoundException() {
    String sellerId = "missing-seller";
    String productId = "product-123";
    String buyer = "buyer-123";

    doThrow(new SellerNotFoundException("")).when(sellerValidator).ensureSellerExists(sellerId);

    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void givenSoldProduct_whenAcceptingOffer_thenThrowProductAlreadySoldException() {
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";

    doThrow(new ProductAlreadySoldException("")).when(productValidator).ensureProductNotSold(any());

    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(ProductAlreadySoldException.class);
  }

  @Test
  void givenNoOfferForBuyer_whenAcceptingOffer_thenThrowNoOfferOnProductByBuyerException() {
    String sellerId = "seller-123";
    String productId = "product-123";
    String buyer = "buyer-123";

    doThrow(new NoOfferOnProductByBuyerException(""))
        .when(offerValidator)
        .ensureBuyerHasOfferOnProduct(any(), any());

    assertThatThrownBy(() -> service.acceptOffer(sellerId, productId, buyer))
        .isInstanceOf(NoOfferOnProductByBuyerException.class);
  }

  private OfferDto validOfferDto() {
    OfferDto dto = new OfferDto();
    dto.productId = "product-123";
    dto.buyer = "buyer-123";
    dto.message = "I can pay today and pick this product up immediately after your confirmation.";
    dto.amount = 150.0;
    return dto;
  }

  private Product existingProduct() {
    return new Product(
        "Laptop", "Gaming laptop", 100.0, ProductCategory.ELECTRONICS, "product-123", "seller-123");
  }
}
