package org.example.task_12_spring_data_jdbc.repository;

import lombok.AllArgsConstructor;
import org.example.task_12_spring_data_jdbc.entity.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class BookDao implements BookRepository {

    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Book> findAll() {
        String sql = "SELECT * FROM book";
        return jdbcTemplate.query(sql, new BookRowMapper());
    }

    @Override
    public Optional<Book> findById(int id) {
        String sql = "SELECT * FROM book WHERE id = ?";
        Book book = jdbcTemplate.queryForObject(sql, new BookRowMapper(), id);
        return book == null ? Optional.empty() : Optional.of(book);
    }

    @Override
    public Book save(Book book) {
        if (book.getId() == null) {
            String sql = "INSERT INTO book (title,author,publishYear) VALUES (?,?,?)";
            jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getPublishYear());
            Integer id = jdbcTemplate.queryForObject("select max(id) from book", Integer.class);
            book.setId(id);
        } else {
            String sql = "UPDATE book SET title=?,author=?,publishYear=? WHERE id=?";
            jdbcTemplate.update(sql, book.getTitle(), book.getAuthor(), book.getPublishYear(), book.getId());
        }
        return book;
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM book WHERE id=?";
        jdbcTemplate.update(sql, id);
    }
}
