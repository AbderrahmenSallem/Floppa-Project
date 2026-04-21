package ca.ulaval.glo2003.api.exceptionmappers;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;

import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

import org.junit.jupiter.api.Test;

class UnhandledThrowableMapperTest {

  private final UnhandledThrowableMapper mapper = new UnhandledThrowableMapper();

  @Test
  void givenNotFoundException_whenMapping_thenPropagatesResponse() {
    var response = mapper.toResponse(new NotFoundException());

    assertThat(response.getStatus()).isEqualTo(404);
  }

  @Test
  void givenNotAllowedException_whenMapping_thenPropagatesResponse() {
    var response = mapper.toResponse(new NotAllowedException(Response.status(405).build()));

    assertThat(response.getStatus()).isEqualTo(405);
  }

  @Test
  void givenUnhandledRuntime_whenMapping_thenReturnsInternalServerError() {
    var response = mapper.toResponse(new IllegalStateException("test"));

    assertThat(response.getStatus()).isEqualTo(500);
    assertThat(response.getEntity()).isInstanceOf(ApiErrorResponse.class);
    ApiErrorResponse body = (ApiErrorResponse) response.getEntity();
    assertThat(body.error()).isEqualTo("INTERNAL_ERROR");
  }
}
