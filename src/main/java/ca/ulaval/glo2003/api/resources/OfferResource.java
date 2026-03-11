package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.requests.AcceptOfferRequest;
import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.application.assemblers.OfferAssembler;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.application.services.OfferServiceImpl;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("products/{productId}")
public class OfferResource {
  private final String OFFER_HEADER_KEY = "X-Buyer-Username";
  private final String SELLER_HEADER_KEY = "X-Seller-Id";
  private OfferServiceImpl offerService;

  @Inject
  public OfferResource(OfferServiceImpl offerService) {
    this.offerService = offerService;
  }

  @POST
  @Path("/offers")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response createOffer(
      @PathParam("productId") String productId,
      @HeaderParam(OFFER_HEADER_KEY) String buyer,
      @Valid CreateOfferRequest createOfferRequest,
      @Context UriInfo uriInfo) {
    OfferDto offerDto =
        OfferAssembler.createProductDtoFromProductRequest(createOfferRequest, buyer, productId);
    offerService.createOffer(offerDto);
    return Response.status(Response.Status.CREATED).build();
  }

  @POST
  @Path("/sell")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response acceptOffer(
      @PathParam("productId") String productId,
      @HeaderParam(SELLER_HEADER_KEY) String seller,
      @Valid AcceptOfferRequest acceptOfferRequest,
      @Context UriInfo uriInfo) {
    offerService.acceptOffer(seller, productId, acceptOfferRequest.username);
    return Response.status(Response.Status.ACCEPTED).build();
  }
}
