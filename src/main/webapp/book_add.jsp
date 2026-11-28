<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>新增图书</title></head>
<body>
    <h2>发布二手商品</h2>
    <h4 style="color:red;">${msg}</h4>
    <form action="${pageContext.request.contextPath}/book/add" method="post">
        商品名称：<input type="text" name="bookName"><br><br>
        卖家：<input type="text" name="author"><br><br>
        价格：<input type="text" name="price"><br><br>
        <input type="submit" value="提交保存">
    </form>
</body>
</html>