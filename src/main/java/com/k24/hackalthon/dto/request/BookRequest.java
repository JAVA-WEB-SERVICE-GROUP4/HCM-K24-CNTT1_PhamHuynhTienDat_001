package com.k24.hackalthon.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookRequest {

    private String title;
    private String author;
    private double price;
    private String status;
    private String is_deleted;
}
