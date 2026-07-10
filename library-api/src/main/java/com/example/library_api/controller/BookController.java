package com.example.library_api.controller;

import com.example.library_api.dto.CreateBookRequest;
import com.example.library_api.model.Book;
import com.example.library_api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")

public class BookController {
    private final BookService bookService;

    @Autowired
     BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
     List<Book> getBooks(@RequestBody (required = false) String title) {
        if (title == null){
            return bookService.getAllBooks();
        }
        return bookService.getBookByTitle(title);

    }

    @PostMapping
     Book createBook(@RequestBody CreateBookRequest newBook) {
        return bookService.CreateBook(newBook);
    }

    @GetMapping("/{Id}")
    Book getBookId(@PathVariable Long Id){
        return bookService.getBookById(Id);
    }

    @PutMapping("/{Id}")
    Book updateBook(@PathVariable Long Id, @RequestBody Book newBookData){
        return bookService.UpdateBook(Id,newBookData);
    }

    @DeleteMapping("/{Id}")
    void deleteEmployee(@PathVariable Long Id) {
        bookService.deleteViaId(Id);
    }

}
