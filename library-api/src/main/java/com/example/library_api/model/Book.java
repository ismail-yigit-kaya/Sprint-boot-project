package com.example.library_api.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;

import lombok.Data;


import java.time.LocalDate;


@Data

@Entity

@Table(name = "Books")

public class Book {

    @Column(name = "bookId")

    private @Id

    @GeneratedValue Long book_id;


    private String title;


    private String author;


    private String publisher;


    private int pageCount;


    private LocalDate publishDate;


    @ManyToOne

    @JoinColumn(name = "category_id", referencedColumnName = "catId")

    private Category category;


    @JsonIgnore

    public Category getCategory() {

        return category;

    }


    @JsonProperty("category_id")

    public Long getCategoryId() {

        return category == null ? null : category.getId();

    }


    public Book() {

    }


    public Book(String title, String author, String publisher, int pageCount, LocalDate publishDate) {

        this.title = title;

        this.author = author;

        this.pageCount = pageCount;

        this.publisher = publisher;

        this.publishDate = publishDate;

    }

}