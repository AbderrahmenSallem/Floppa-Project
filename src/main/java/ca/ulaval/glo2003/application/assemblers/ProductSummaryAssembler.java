package ca.ulaval.glo2003.application.assemblers;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;

import java.util.List;

public class ProductSummaryAssembler {

  public static ProductSummaryDto toDto(Product product, Seller seller, List<Offer> offers) {
    ProductSummaryDto summary = new ProductSummaryDto();
    summary.id = product.getId();
    summary.createdAt = product.getCreatedAt().toString();
    summary.title = product.getTitle();
    summary.description = product.getDescription();
    summary.suggestedPrice = product.getPrice();
    summary.category = product.getCategory();
    summary.sellerId = product.getSellerId();
    summary.sellerName = seller == null ? null : seller.getName();
    summary.offersCount = offers.size();
    summary.avgOfferAmount =
        offers.isEmpty() ? null : offers.stream().mapToDouble(Offer::getAmount).average().orElse(0);
    summary.sold = product.isSold();
    return summary;
  }
}
