package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.IOfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OfferServiceTest {

  @Mock private IOfferRepository repository;
  @Mock private IProductRepository productRepository;

  @InjectMocks private OfferService service;

  @Test
  void givenValidOffer_whenCreatingOffer_thenRepositoryCreateIsCalled() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    service.createOffer(dto);

    // Assert
    verify(repository).createOffer(any());
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenProductIdIsSet() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    Offer result = service.createOffer(dto);

    // Assert
    assertThat(result.getProductId()).isEqualTo(dto.productId);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenBuyerIsSet() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    Offer result = service.createOffer(dto);

    // Assert
    assertThat(result.getBuyer()).isEqualTo(dto.buyer);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenMessageIsSet() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    Offer result = service.createOffer(dto);

    // Assert
    assertThat(result.getMessage()).isEqualTo(dto.message);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenAmountIsSet() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    Offer result = service.createOffer(dto);

    // Assert
    assertThat(result.getAmount()).isEqualTo(dto.amount);
  }

  @Test
  void givenValidOffer_whenCreatingOffer_thenCreatedAtIsSet() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(false);

    // Act
    Offer result = service.createOffer(dto);

    // Assert
    assertThat(result.getCreatedAt()).isNotNull();
  }

  @Test
  void givenNonExistingProduct_whenCreatingOffer_thenThrowProductNotFoundException() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(false);

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(dto)).isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenAmountLowerOrEqualToProductPrice_whenCreatingOffer_thenThrowInvalidOfferAmountException() {
    // Arrange
    OfferDto dto = validOfferDto();
    dto.amount = 100.0;

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(InvalidOfferAmountException.class);
  }

  @Test
  void givenMessageShorterThanFiftyCharacters_whenCreatingOffer_thenThrowInvalidMessageLengthException() {
    // Arrange
    OfferDto dto = validOfferDto();
    dto.message = "too short";

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(InvalidMessageLengthException.class);
  }

  @Test
  void givenBuyerAlreadyHasOfferOnProduct_whenCreatingOffer_thenThrowAlreadyExistsException() {
    // Arrange
    OfferDto dto = validOfferDto();

    when(productRepository.productExists(dto.productId)).thenReturn(true);
    when(productRepository.getProduct(dto.productId)).thenReturn(existingProduct());
    when(repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)).thenReturn(true);

    // Act & Assert
    assertThatThrownBy(() -> service.createOffer(dto))
        .isInstanceOf(BuyerOfferOnProductAlreadyExistsException.class);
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
        "Laptop",
        "Gaming laptop",
        100.0,
        ProductCategory.ELECTRONICS,
        "product-123",
        "seller-123");
  }
}
