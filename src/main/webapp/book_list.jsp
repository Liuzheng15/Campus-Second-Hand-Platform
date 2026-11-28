<!-- 完善了商品列表展示 --><!-- 完善了商品列表展示 -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>图书列表</title></head>
<body>
    <h2>校园二手交易平台 - 商品列表</h2>
    <a href="${pageContext.request.contextPath}/logout">注销</a>
    <a href="${pageContext.request.contextPath}/book/add">发布二手商品</a>
    <table border="1" cellspacing="0" cellpadding="5" style="margin-top: 20px;">
        <tr>
            <th>ID</th><<th>商品名称</th><th>卖家</th><th>价格</th><th>创建时间</th>
        </tr>
        <c:forEach items="${bookList}" var="book">
            <tr>
                <td>${book.id}</td>
                <td>${book.bookName}</td>
                <td>${book.author}</td>
                <td>${book.price}</td>
                <td>${book.createTime}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>