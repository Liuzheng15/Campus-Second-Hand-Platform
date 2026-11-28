package com.example.servlet;

import com.example.entity.Book;
import com.example.service.BookService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/book/*")
public class BookServlet extends HttpServlet {
    private BookService bookService = new BookService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();

        if ("/list".equals(path)) {
            List<Book> books = bookService.getAllBooks();
            req.setAttribute("bookList", books);
            req.getRequestDispatcher("/book_list.jsp").forward(req, resp);
        } else if ("/add".equals(path)) {
            req.getRequestDispatcher("/book_add.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        Book book = new Book();
        book.setBookName(req.getParameter("bookName"));
        book.setAuthor(req.getParameter("author"));
        book.setPrice(new BigDecimal(req.getParameter("price")));

        String result = bookService.addBook(book);
        if ("success".equals(result)) {
            resp.sendRedirect(req.getContextPath() + "/book/list");
        } else {
            req.setAttribute("msg", result);
            req.getRequestDispatcher("/book_add.jsp").forward(req, resp);
        }
    }
}