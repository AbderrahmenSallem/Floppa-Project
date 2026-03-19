package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

import java.time.Instant;

@Entity("offers")
public class OfferEntity {

    @Id
    private String id;

    private String message;
    private double amount;
    private String productId;
    private String buyer;
    private Instant createdAt;
    private Boolean winner;

    public OfferEntity() {
        // Required by Morphia
    }

    public OfferEntity(
            String id,
            String message,
            double amount,
            String productId,
            String buyer,
            Instant createdAt,
            Boolean winner) {
        this.id = id;
        this.message = message;
        this.amount = amount;
        this.productId = productId;
        this.buyer = buyer;
        this.createdAt = createdAt;
        this.winner = winner;
    }

    public String getId() { return id; }
    public String getMessage() { return message; }
    public double getAmount() { return amount; }
    public String getProductId() { return productId; }
    public String getBuyer() { return buyer; }
    public Instant getCreatedAt() { return createdAt; }
    public Boolean getWinner() { return winner; }

    public void setWinner(Boolean winner) {
        this.winner = winner;
    }
}