package com.example.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

// 拦截所有请求
@WebFilter("/*")
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        // 强转为 Http 协议对象
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 获取请求的 URI
        String uri = request.getRequestURI();

        // 1. 放行规则：如果是登录页面、登录请求、或者静态资源，直接放行
        if (uri.contains("/login.jsp") || uri.contains("/login") || uri.contains("/css/") || uri.contains("/js/")) {
            chain.doFilter(req, resp);
            return;
        }

        // 2. 检查 Session 里有没有登录信息
        HttpSession session = request.getSession();
        Object user = session.getAttribute("loginUser");

        if (user != null) {
            // 已经登录，放行
            chain.doFilter(req, resp);
        } else {
            // 没登录，强制重定向到登录页
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {}
}