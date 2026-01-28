package ca.ulaval.glo2003.application.assemblers;

import ca.ulaval.glo2003.api.requests.CreateSellerRequest;
import ca.ulaval.glo2003.application.dtos.SellerDto;

public class SellerAssembler {
  public SellerDto assemble(CreateSellerRequest request) {
    return new SellerDto(
        request.name, request.birthdate, request.email, request.phoneNumber, request.bio);
  }
}
