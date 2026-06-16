package com.k24.hackalthon.repository;

import com.k24.hackalthon.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
