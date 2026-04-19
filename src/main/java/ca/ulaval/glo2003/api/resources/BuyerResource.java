package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.responses.FavoritesResponse;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.services.FavoriteServiceImpl;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/buyers")
public class BuyerResource {

  private FavoriteServiceImpl favoriteService;

  @Inject
  public BuyerResource(FavoriteServiceImpl favoriteService) {
    this.favoriteService = favoriteService;
  }

  @GET
  @Path("{username}/favorites")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getFavorites(@PathParam("username") String username) {
    List<ProductSummaryDto> favorites = favoriteService.getFavorites(username);
    FavoritesResponse response = FavoritesResponse.from(favorites);
    return Response.ok(response).build();
  }
}
