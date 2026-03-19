package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OfferEntityTest {

    private OfferEntity entity;
    private final String ID = "buyer1_product1";
    private final String MESSAGE = "offer message";
    private final double AMOUNT = 100.0;
    private final String PRODUCT_ID = "product1";
    private final String BUYER = "buyer1";
    private final Instant CREATED_AT = Instant.now();

    @BeforeEach
    void setUp() {
        entity = new OfferEntity(ID, MESSAGE, AMOUNT, PRODUCT_ID, BUYER, CREATED_AT, false);
    }

    @Test
    void getters_returnCorrectValues() {
        assertThat(entity.getId()).isEqualTo(ID);
        assertThat(entity.getMessage()).isEqualTo(MESSAGE);
        assertThat(entity.getAmount()).isEqualTo(AMOUNT);
        assertThat(entity.getProductId()).isEqualTo(PRODUCT_ID);
        assertThat(entity.getBuyer()).isEqualTo(BUYER);
        assertThat(entity.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(entity.getWinner()).isFalse();
    }

    @Test
    void setWinner_updatesValue() {
        entity.setWinner(true);
        assertThat(entity.getWinner()).isTrue();
    }
}