package ca.ulaval.glo2003.api.assemblers;

import ca.ulaval.glo2003.api.responses.ProductResponse;
import ca.ulaval.glo2003.api.responses.SellerResponse;
import ca.ulaval.glo2003.application.services.SellerServiceImpl;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;

public class SellerResponseAssembler {

  private final SellerServiceImpl sellerService;
  private final ProductRepository productRepository;
  private final OfferRepository offerRepository;

  public SellerResponseAssembler(
      SellerServiceImpl sellerService,
      ProductRepository productRepository,
      OfferRepository offerRepository) {
    this.sellerService = sellerService;
    this.productRepository = productRepository;
    this.offerRepository = offerRepository;
  }

  public SellerResponse assemble(String sellerId) {
    Seller seller = sellerService.getSeller(sellerId);
    SellerResponse response = SellerResponse.from(seller);
    response.products =
        productRepository.getProducts(sellerId).stream()
            .map(
                product ->
                    ProductResponse.from(
                        product, offerRepository.getOffersByProductId(product.getId())))
            .toList();
    return response;
  }
}
