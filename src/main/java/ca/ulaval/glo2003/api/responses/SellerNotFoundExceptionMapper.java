package ca.ulaval.glo2003.api.responses;
import ca.ulaval.glo2003.entities.exceptions.SellerNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class SellerNotFoundExceptionMapper
        implements ExceptionMapper<SellerNotFoundException> {

    @Override
    public Response toResponse(SellerNotFoundException ex) {
        ApiError error = new ApiError("NOT_FOUND", ex.getMessage());

        return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
    }
}