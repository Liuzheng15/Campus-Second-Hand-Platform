package com.example.servlet;

import com.example.dao.UserDao;
import com.example.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

// 映射路径为 /login
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 如果是 GET 请求（比如直接在浏览器输入 /login），重定向到登录页面
        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置编码，防止中文用户名乱码
        req.setCharacterEncoding("UTF-8");

        // 1. 接收表单传来的用户名和密码
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 2. 调用 DAO 去数据库里查人
        User user = userDao.findByUsernameAndPassword(username, password);

        if (user != null) {
            // 3. 查到了，说明密码正确。把用户信息存入 Session
            HttpSession session = req.getSession();
            session.setAttribute("loginUser", user);

            // 4. 登录成功，重定向到图书列表页
            resp.sendRedirect(req.getContextPath() + "/book/list");
        } else {
            // 5. 没查到，说明账号或密码错误。把错误信息传回前端
            req.setAttribute("msg", "用户名或密码错误！");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}