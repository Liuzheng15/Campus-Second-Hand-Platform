package com.example.service;

import com.example.dao.BookDao;
import com.example.entity.Book;
import java.math.BigDecimal;
import java.util.List;

public class BookService {
    private BookDao bookDao = new BookDao();

    public List<Book> getAllBooks() {
        return bookDao.findAll();
    }

    public String addBook(Book book) {
        if (book.getBookName() == null || book.getBookName().trim().isEmpty()) {
            return "书名不能为空！";
        }
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            return "图书价格必须大于 0！";
        }
        return bookDao.insert(book) ? "success" : "新增失败";
    }
}