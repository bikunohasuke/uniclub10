package com.example.uniclub10.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Entity(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String information;
    private double price;

    @ManyToOne
    @JoinColumn(name = "id_brand")
    private Brand brand;

    private LocalDateTime createDate;

    @OneToMany(mappedBy = "product")
    private Set<Variant> variants;
}
