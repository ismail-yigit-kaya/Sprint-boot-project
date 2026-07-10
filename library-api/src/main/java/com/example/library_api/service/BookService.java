package com.example.library_api.service;


import com.example.library_api.dto.CreateBookRequest;

import com.example.library_api.model.Book;

import com.example.library_api.model.Category;

import com.example.library_api.repository.BookRepository;

import com.example.library_api.repository.CategoryRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;


import java.util.List;


@Service

public class BookService {

    private final BookRepository bookRepository;

    private final CategoryRepository categoryRepository;


    @Autowired

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository) {

        this.bookRepository = bookRepository;

        this.categoryRepository = categoryRepository;

    }


    public List<Book> getAllBooks(){

        return bookRepository.findAll();

    }


    public Book CreateBook(CreateBookRequest request){

        if (request.categoryId() == null) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "category_id is required");

        }


        Category category = categoryRepository.findById(request.categoryId())

                .orElseThrow(() -> new ResponseStatusException(

                        HttpStatus.NOT_FOUND,

                        "Category not found: " + request.categoryId()

                ));


        Book newBook = new Book(

                request.title(),

                request.author(),

                request.publisher(),

                request.pageCount(),

                request.publishDate()

        );

        newBook.setCategory(category);

        return bookRepository.save(newBook);

    }


    public Book getBookById(Long Id){

        return bookRepository.findById(Id).orElseThrow(() -> new RuntimeException("Kitap bulunamadı"));

    }

    public List<Book> getBookByTitle(String title){
        return List.of(bookRepository.findByTitle(title));
    }


    public Book UpdateBook(Long Id, Book newBookData){

        Book existingBook = bookRepository.findById(Id).orElse(null);


        if(existingBook != null){

            existingBook.setTitle(newBookData.getTitle());

            existingBook.setAuthor(newBookData.getAuthor());

            existingBook.setPublisher(newBookData.getPublisher());

            existingBook.setPageCount(newBookData.getPageCount());

            existingBook.setPublishDate(newBookData.getPublishDate());

        }

        return bookRepository.save(existingBook);

    }


    public void deleteViaId(Long Id) {

        bookRepository.deleteById(Id);

    }

}