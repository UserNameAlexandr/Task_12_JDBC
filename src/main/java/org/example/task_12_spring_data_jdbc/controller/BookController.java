package org.example.task_12_spring_data_jdbc.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.task_12_spring_data_jdbc.entity.Book;
import org.example.task_12_spring_data_jdbc.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@AllArgsConstructor
public class BookController {

    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> findAll() {
        return ResponseEntity.ok(bookService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(bookService.findById(id));
    }

    @PostMapping("/new")
    public ResponseEntity<Book> save(@RequestBody Book book) {
        bookService.save(book);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<Book> update(@PathVariable int id, @Valid @RequestBody Book book) {
        book.setId(id);
        return ResponseEntity.ok(bookService.update(book));
    }

    @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@RequestBody Book book) {
        bookService.deleteById(book.getId());
        return ResponseEntity.ok().build();
    }
}
