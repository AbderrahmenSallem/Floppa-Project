package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductEntityTest {

    private ProductEntity entity;

    @BeforeEach
    void setUp() {
        entity = new ProductEntity(
                "id1",
                "title",
                "desc",
                10.0,
                "BOOK",
                Instant.now(),
                "seller1",
                false
        );
    }

    @Test
    void getters_returnCorrectValues() {
        assertThat(entity.getId()).isEqualTo("id1");
        assertThat(entity.getTitle()).isEqualTo("title");
        assertThat(entity.getDescription()).isEqualTo("desc");
        assertThat(entity.getPrice()).isEqualTo(10.0);
        assertThat(entity.getCategory()).isEqualTo("BOOK");
        assertThat(entity.getSellerId()).isEqualTo("seller1");
        assertThat(entity.getSold()).isFalse();
    }
}