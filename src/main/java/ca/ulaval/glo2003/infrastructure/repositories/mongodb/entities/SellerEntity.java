package ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("sellers")
public class SellerEntity {
    private String name;
    private String birthdate;
    private String email;
    private String phoneNumber;
    private String bio;
    @Id
    private String id;
    private String creationDate;

    public SellerEntity(){
        // Required by Morphia
    }

    public SellerEntity(
            String name,
            String birthdate,
            String email,
            String phoneNumber,
            String bio,
            String id,
            String creationDate) {
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
        this.id = id;
        this.creationDate = creationDate;
    }

    public String getName() {
        return name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public String getId() {
        return id;
    }

    public String getCreationDate() {
        return creationDate;
    }
}
