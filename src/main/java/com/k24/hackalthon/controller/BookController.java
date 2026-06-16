package com.k24.hackalthon.controller;

import com.k24.hackalthon.dto.request.BookRequest;
import com.k24.hackalthon.dto.response.BookResponse;
import com.k24.hackalthon.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> createNewBook(@Valid @RequestBody BookRequest request){
        BookResponse bookResponse= bookService.createNewBook(request);
        return new ResponseEntity<>(bookResponse, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBook(){
        List<BookResponse> books= bookService.getAllBook();
        if (!books.isEmpty()){
            return ResponseEntity.ok(books);

        }
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id){
        BookResponse bookResponse =bookService.getBookById(id);
        if (bookResponse!=null){
            return ResponseEntity.ok(bookResponse);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id){
        bookService.deleteBookById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBookById(@Valid @PathVariable Long id, @RequestBody BookRequest request){
        BookResponse bookResponse =bookService.updateBookById(id,request);
        if (bookResponse!=null){
            return ResponseEntity.ok(bookResponse);
        }
        return ResponseEntity.notFound().build();
    }
}
