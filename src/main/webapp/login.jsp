<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>系统登录</title>
</head>
<body>
    <h2>校园二手交易平台 - 登录</h2>
<!-- 优化了登录界面的排版 -->
    <!-- 这里用来显示后端传回来的错误信息，比如“用户名或密码错误” -->
    <h4 style="color:red;">${msg}</h4>

    <!-- 表单提交给 /login 这个 Servlet，使用 POST 方法 -->
    <form action="${pageContext.request.contextPath}/login" method="post">
        用户名：<input type="text" name="username"><br><br>
        密&nbsp;&nbsp;&nbsp;码：<input type="password" name="password"><br><br>
        <input type="submit" value="登 录">
    </form>
</body>
</html>