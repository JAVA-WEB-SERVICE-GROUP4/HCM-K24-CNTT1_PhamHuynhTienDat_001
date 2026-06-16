package com.k24.hackalthon.mapper;

import com.k24.hackalthon.dto.request.BookRequest;
import com.k24.hackalthon.dto.response.BookResponse;
import com.k24.hackalthon.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public Book toEntity(BookRequest request){
        if(request==null) return null;
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setStatus(request.getStatus());
        book.setIs_deleted(request.getIs_deleted());
        return book;
    }

    public BookResponse toResponse(Book book){
        if (book==null) return null;
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setPrice(book.getPrice());
        response.setStatus(book.getStatus());
        return response;
    }
}
