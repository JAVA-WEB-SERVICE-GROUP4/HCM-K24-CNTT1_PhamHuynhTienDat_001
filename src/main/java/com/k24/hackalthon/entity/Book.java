package com.k24.hackalthon.entity;

import com.k24.hackalthon.dto.request.BookRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "books")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter


public class Book {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "ten sach khong duoc de trong")
    private String title;
    @NotBlank(message = "ten tac gia khong duco de trong")
    private String author;
    @DecimalMin(value = "0.0",inclusive = true,message = "gia sach khong duoc <0")
    private double price;
    private String status;
    private String is_deleted;
}
