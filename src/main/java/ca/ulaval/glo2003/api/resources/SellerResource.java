package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.requests.CreateSellerRequest;
import ca.ulaval.glo2003.application.assemblers.SellerAssembler;
import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.services.ISellerService;
import ca.ulaval.glo2003.entities.Seller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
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
}
