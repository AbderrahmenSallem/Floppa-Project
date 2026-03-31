package ca.ulaval.glo2003.api.assemblers;

import ca.ulaval.glo2003.api.responses.ProductResponse;
import ca.ulaval.glo2003.api.responses.SellerResponse;
import ca.ulaval.glo2003.application.services.SellerServiceImpl;
import ca.ulaval.glo2003.entities.Seller;

public class SellerResponseAssembler {

  private final SellerServiceImpl sellerService;

  public SellerResponseAssembler(SellerServiceImpl sellerService) {
    this.sellerService = sellerService;
  }

  public SellerResponse assemble(String sellerId) {
    Seller seller = sellerService.getSeller(sellerId);
    SellerResponse response = SellerResponse.from(seller);
    response.products =
        sellerService.getProducts(sellerId).stream()
            .map(
                product ->
                    ProductResponse.from(
                        product, sellerService.getOffersByProductId(product.getId())))
            .toList();
    return response;
  }
}
