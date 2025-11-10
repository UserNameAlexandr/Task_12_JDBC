package org.example.task_12_spring_data_jdbc.controller;

import org.example.task_12_spring_data_jdbc.Task12SpringDataJdbcApplication;
import org.example.task_12_spring_data_jdbc.entity.Book;
import org.example.task_12_spring_data_jdbc.repository.BookDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = Task12SpringDataJdbcApplication.class)
@AutoConfigureMockMvc
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private BookDao bookDao;

    @Test
    void getAllBooks() throws Exception {
        Book book = new Book(1, "Title1", "Author1",1908);
        String sql = "INSERT INTO book (title,author,publishYear) VALUES (?,?,?)";
        jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getPublishYear());

        mockMvc.perform(get("/book"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[0].id").value(1))
                .andExpect(jsonPath("$.[0].title").value("Title1"))
                .andExpect(jsonPath("$.[0].author").value("Author1"))
                .andExpect(jsonPath("$.[0].publishYear").value("1908"));
    }

    @Test
    void getBookById() throws Exception {
        Book book = new Book(1, "Title1", "Author1",1908);
        String sql = "INSERT INTO book (title,author,publishYear) VALUES (?,?,?)";
        jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getPublishYear());
        Integer id = jdbcTemplate.queryForObject("SELECT MAX(id) FROM book", Integer.class);

        mockMvc.perform(get("/book/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Title1"))
                .andExpect(jsonPath("$.author").value("Author1"))
                .andExpect(jsonPath("$.publishYear").value("1908"));
    }

    @Test
    void saveBookTest() {
        Book book = new Book(1, "Title1", "Author1",1908);
        Book result = bookDao.save(book);
        assertNotNull(result.getId());
        assertEquals("Title1", result.getTitle());
    }

    @Test
    void updateBookTest() {
        Book oldBook = new Book(1, "Title1", "Author1",1908);
        Book newBook = new Book( "Title2", "Author2",1908);
        String sql = "INSERT INTO book (title,author,publishYear) VALUES (?,?,?)";
        jdbcTemplate.update(sql, oldBook.getTitle(), oldBook.getAuthor(), oldBook.getPublishYear());
        Integer id = jdbcTemplate.queryForObject("SELECT MAX(id) FROM book", Integer.class);
        oldBook.setId(id);
        Book result = bookDao.save(newBook);
        assertEquals("Title2", result.getTitle());
    }

    @Test
    void delete_ShouldRemoveBook() {
        Book book = new Book( "Title1", "Author1",1908);
        String sql = "INSERT INTO book (title,author,publishYear) VALUES (?,?,?)";
        jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getPublishYear());
        Integer id = jdbcTemplate.queryForObject("SELECT MAX(id) FROM book", Integer.class);
        bookDao.delete(id);

        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM book WHERE id = ?", Integer.class, id);
        assertEquals(0, count);
    }

}
