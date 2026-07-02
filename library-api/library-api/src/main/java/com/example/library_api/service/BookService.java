package com.example.library_api.service;

import com.example.library_api.model.Book;
import com.example.library_api.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book CreateBook(Book newBook){
        return bookRepository.save(newBook);
    }

    public Optional<Book> getBookById(Long Id){
        return bookRepository.findById(Id);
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
