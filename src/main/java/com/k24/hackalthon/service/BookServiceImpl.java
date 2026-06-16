package com.k24.hackalthon.service;

import com.k24.hackalthon.dto.request.BookRequest;
import com.k24.hackalthon.dto.response.BookResponse;
import com.k24.hackalthon.entity.Book;
import com.k24.hackalthon.mapper.BookMapper;
import com.k24.hackalthon.repository.BookRepository;
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService{
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private BookMapper bookMapper;

    @Override
    public BookResponse createNewBook(BookRequest request) {
        Book book = bookMapper.toEntity(request);
        Book bookSave = bookRepository.save(book);
        return bookMapper.toResponse(bookSave);
    }



    @Override
    public List<BookResponse> getAllBook() {
        List<Book> books = bookRepository.findAll();
        return books.stream().map(bookMapper::toResponse).toList();
    }

    @Override
    public BookResponse getBookById(Long id) {
        Book book =bookRepository.findById(id).orElseThrow(()->new RuntimeException("khong tim thay book voi id"+id));
        return bookMapper.toResponse(book);
    }

    @Override
    public BookResponse updateBookById(Long id, BookRequest request) {
        Book book =bookRepository.findById(id).orElseThrow(()->new RuntimeException("khong tim thay book voi id"+id));
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setStatus(request.getStatus());
        book.setIs_deleted(request.getIs_deleted());
        Book bookSave= bookRepository.save(book);
        return bookMapper.toResponse(bookSave);
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }
}
