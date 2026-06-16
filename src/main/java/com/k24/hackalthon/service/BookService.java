package com.k24.hackalthon.service;

import com.k24.hackalthon.dto.request.BookRequest;
import com.k24.hackalthon.dto.response.BookResponse;

import java.util.List;

public interface BookService {
    BookResponse createNewBook(BookRequest request);
    List<BookResponse> getAllBook();
    BookResponse getBookById(Long id);
    BookResponse updateBookById(Long id,BookRequest request);
    void deleteBookById(Long id);
}
