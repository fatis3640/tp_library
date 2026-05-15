package com.example.tp_library.entity;

import jakarta.persistence.*;
        import jakarta.validation.constraints.*;
        import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @Min(1)
    private int pages;

    @Min(0)
    private double price;
}

