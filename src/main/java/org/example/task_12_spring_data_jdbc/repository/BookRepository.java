package org.example.task_12_spring_data_jdbc.repository;


import org.example.task_12_spring_data_jdbc.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();
    Optional<Book> findById(int id);
    Book save(Book book);
    void delete(Integer id);

}
