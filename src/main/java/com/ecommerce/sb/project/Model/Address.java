package com.ecommerce.sb.project.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId;
    @Size(min = 5, message = "Streat name must be 5 char..!")
    private String streat;
    @NotBlank
    @Size(min = 5, message = "Building name muct be 5 char..!")
    private String buildingName;
    @Size(min = 4, message = "city name muct be 4 char..!")
    private String city;
    @Size(min = 4, message = "state name must be 4 char..!")
    private String state;
    @Size(min = 2, message = "country name must be 2 char..!")
    @NotBlank
    private String country;
    @NotBlank
    @Size(min = 6, message = "pincide must be 6 char..!")
    private String pincode;

    @ToString.Exclude
    @ManyToMany
    private List<User> users = new ArrayList<>();


    public Address(String streat, String buildingName, String city, String state, String country, String pincode) {
        this.streat = streat;
        this.buildingName = buildingName;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pincode = pincode;
    }


}
