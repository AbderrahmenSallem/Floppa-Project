package ca.ulaval.glo2003.application.assemblers;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.api.requests.CreateSellerRequest;
import ca.ulaval.glo2003.application.dtos.SellerDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SellerAssemblerTest {

    private static final String NAME = "John Doe";
    private static final String BIRTHDATE = "1990-01-01";
    private static final String EMAIL = "john.doe@example.com";
    private static final String PHONE_NUMBER = "418-123-4567";
    private static final String BIO = "Experienced seller with 10 years in the industry.";

    private SellerAssembler sellerAssembler;

    @BeforeEach
    void setUp() {
        sellerAssembler = new SellerAssembler();
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenDtoIsNotNull() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto).isNotNull();
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenNameIsMapped() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto.name).isEqualTo(NAME);
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenBirthdateIsMapped() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto.birthdate).isEqualTo(BIRTHDATE);
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenEmailIsMapped() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto.email).isEqualTo(EMAIL);
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenPhoneNumberIsMapped() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto.phoneNumber).isEqualTo(PHONE_NUMBER);
    }

    @Test
    void givenCreateSellerRequest_whenAssembling_thenBioIsMapped() {
        CreateSellerRequest request = new CreateSellerRequest();
        request.name = NAME;
        request.birthdate = BIRTHDATE;
        request.email = EMAIL;
        request.phoneNumber = PHONE_NUMBER;
        request.bio = BIO;

        SellerDto dto = sellerAssembler.assemble(request);

        assertThat(dto.bio).isEqualTo(BIO);
    }
}
