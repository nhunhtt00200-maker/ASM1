<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Login</title>
        <style>
            body {
                background: rgb(255, 242, 215);
                color: rgb(235, 154, 178);
                font-family: Verdana, Geneva, Tahoma, sans-serif, sans-serif;
            }

            .login {
                margin: auto;
                width: 30rem;
                min-height: 2rem;
                background-color: rgb(255, 219, 218);
                border-radius: 2rem;
                margin-top: 3rem;
                padding: 3rem;
                box-sizing: border-box;
            }

            .login h1 {
                text-align: center;
                margin-top: 0;
                color: rgb(226, 115, 150);
            }
            .login input {
                background-color: rgb(255, 242, 215);
                border: none;
                width: 95%;
                padding: 0.5rem;
                margin: 0.5rem 0rem;
            }
            .login label {
                font-size: large;
                font-weight: 700;
            }
            .login a{
                text-decoration: none;
                color: rgb(158, 194, 198);
                font-size: large;
                font-weight: 700;
            }
            .login button {
                background-color: rgb(235, 154, 178);
                border: none;
                color: white;
                width: 5rem;
                height: 3rem;
                border-radius: 1rem;
                font-size: large;
                font-weight: 700;
                display: block;
                margin: 2rem auto;
            }
        </style>
    </head>
    <body>
        <div class="login">
            <h1>Login</h1>
            <form action="${pageContext.request.contextPath}/login" method="post">
                
                <label for="username">Username:</label><br>
                <input type="text" id="username" name="username" value="${param.username}"><br>
                <span style="color: red; font-size: 14px;">${errors.username}</span>
                <br><br>

                <label for="password">Password:</label><br>
                <input type="password" id="password" name="password"><br>
                <span style="color: red; font-size: 14px;">${errors.password}</span>
                <br><br>

                <c:if test="${not empty errors.loginFailed}">
                    <p style="color: red; font-weight: bold;">${errors.loginFailed}</p>
                </c:if>

                <a href="forgot-password.jsp">Remember me?</a><br><br>
                <button type="submit">Login</button>
            </form>
        </div>
    </body>
</html>
