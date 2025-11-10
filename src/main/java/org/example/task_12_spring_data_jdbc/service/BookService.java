package org.example.task_12_spring_data_jdbc.service;

import lombok.AllArgsConstructor;
import org.example.task_12_spring_data_jdbc.entity.Book;
import org.example.task_12_spring_data_jdbc.exception.BookNotFoundException;
import org.example.task_12_spring_data_jdbc.repository.BookDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class BookService {

    private BookDao bookDao;

    @Transactional
    public List<Book> findAll() {
        return bookDao.findAll();
    }

    @Transactional
    public Book findById(Integer id) {
        return bookDao.findById(id).orElseThrow(() ->
                new BookNotFoundException("Book with id " + id + " not found"));
    }

    @Transactional
    public void save(Book book) {
        bookDao.save(book);
    }

    @Transactional
    public Book update (Book book) {
        Book updateBook = bookDao.findById(book.getId()).orElseThrow(() ->
                new BookNotFoundException("Book with id " + book.getId() + " not found"));
        if (book.getTitle() != null) updateBook.setTitle(book.getTitle());
        if (book.getAuthor()  != null) updateBook.setAuthor(book.getAuthor());
        if (book.getPublishYear() != null) updateBook.setPublishYear(book.getPublishYear());
        return bookDao.save(updateBook);
    }

    @Transactional
    public void deleteById(Integer id) {
        if (bookDao.findById(id).isPresent()) {
            bookDao.delete(id);
        }else throw new BookNotFoundException("Book with id " + id + " not found");
    }

}
