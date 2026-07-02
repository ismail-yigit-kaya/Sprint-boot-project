package com.example.library_api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
@Entity
@Table(name = "Categories")
public class Category {

    @Column(name = "catId")
    private @Id
    @GeneratedValue Long id;

    String category;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Book> book;

    public Category() {}

    public Category(String category) {
        this.category = category;
    }
}
