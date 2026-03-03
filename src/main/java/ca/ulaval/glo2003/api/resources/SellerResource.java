package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.requests.CreateSellerRequest;
import ca.ulaval.glo2003.api.responses.ProductResponse;
import ca.ulaval.glo2003.api.responses.SellerResponse;
import ca.ulaval.glo2003.application.assemblers.SellerAssembler;
import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.services.ISellerService;
import ca.ulaval.glo2003.entities.Seller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("sellers")
public class SellerResource {

  private ISellerService sellerService;

  @Inject
  public SellerResource(ISellerService sellerService) {
    this.sellerService = sellerService;
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response createSeller(@Valid CreateSellerRequest request, @Context UriInfo uriInfo) {

    SellerDto dto = new SellerAssembler().assemble(request);
    Seller seller = sellerService.createSeller(dto);

    URI location = uriInfo.getAbsolutePathBuilder().path(seller.getId()).build();

    return Response.created(location).build();
  }

  @GET
  @Path("{sellerId}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getSeller(@PathParam("sellerId") String sellerId) {
    Seller seller = sellerService.getSeller(sellerId);
    SellerResponse response = SellerResponse.from(seller);
    response.products =
            sellerService.getProducts(sellerId).stream()
                    .map(product -> ProductResponse.from(
                            product,
                            sellerService.getOffersByProductId(product.getId())
                    ))
                    .toList();
    return Response.ok(response).build();
  }
}
