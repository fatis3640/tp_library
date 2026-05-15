package com.example.tp_library;

import com.example.tp_library.entity.Book;
import com.example.tp_library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpLibraryApplication {



    public static void main(String[] args) {
        SpringApplication.run(TpLibraryApplication.class, args);
    }

}
