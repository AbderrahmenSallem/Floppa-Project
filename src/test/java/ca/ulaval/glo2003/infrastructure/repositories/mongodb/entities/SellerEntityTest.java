package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SellerEntityTest {

    private SellerEntity entity;

    @BeforeEach
    void setUp() {
        entity = new SellerEntity(
                "Alice",
                "2000-01-01",
                "alice@mail.com",
                "123",
                "bio",
                "id1",
                "2024-01-01"
        );
    }

    @Test
    void getters_returnCorrectValues() {
        assertThat(entity.getName()).isEqualTo("Alice");
        assertThat(entity.getBirthdate()).isEqualTo("2000-01-01");
        assertThat(entity.getEmail()).isEqualTo("alice@mail.com");
        assertThat(entity.getPhoneNumber()).isEqualTo("123");
        assertThat(entity.getBio()).isEqualTo("bio");
        assertThat(entity.getId()).isEqualTo("id1");
        assertThat(entity.getCreationDate()).isEqualTo("2024-01-01");
    }
}