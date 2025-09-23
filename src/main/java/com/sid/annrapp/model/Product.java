package com.sid.annrapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String categoryId;
    private String availability;
    private String badge;
    private Double price;

    @ElementCollection
    private List<String> features;

    private Double rating;
    private Integer reviewCount;

    @Column(length = 1000)
    private String description;
    private String shortDescription;
    private String image;

    @ElementCollection
    private List<String> images;

    @ElementCollection
    private List<String> sizes;

    @ElementCollection
    private List<String> colors;

    private String material;
    private String brand;
    private String ageRange;

    @ElementCollection
    private List<String> tags;

    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
}
