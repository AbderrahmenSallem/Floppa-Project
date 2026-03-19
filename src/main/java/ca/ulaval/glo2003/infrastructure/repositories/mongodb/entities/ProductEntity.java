package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

import java.time.Instant;

@Entity("products")
public class ProductEntity {

    @Id
    private String id;

    private String title;
    private String description;
    private double price;
    private String category; // store enum as String
    private Instant createdAt;
    private String sellerId;
    private Boolean sold;

    public ProductEntity() {
        // Required by Morphia
    }

    public ProductEntity(
            String id,
            String title,
            String description,
            double price,
            String category,
            Instant createdAt,
            String sellerId,
            Boolean sold) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.category = category;
        this.createdAt = createdAt;
        this.sellerId = sellerId;
        this.sold = sold;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public Instant getCreatedAt() { return createdAt; }
    public String getSellerId() { return sellerId; }
    public Boolean getSold() { return sold; }
}