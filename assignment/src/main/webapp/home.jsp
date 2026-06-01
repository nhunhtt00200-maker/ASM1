<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Home</title>
        <style>
            body {
                margin: 0;
                padding: 0;
                font-family: Verdana, Geneva, Tahoma, sans-serif, sans-serif;
            }

            nav {
                background-color: rgb(255, 242, 215);
                padding: 20px;
                width: 100%;
                min-height: 60px;
                box-sizing: border-box;
            }

            nav h1 {
                display: inline-block;
                margin: 0;
                padding: 0;
                color: rgb(226, 115, 150);
            }

            nav ul {
                list-style-type: none;
                margin: 0;
                padding: 0;
                display: inline-block;
                margin-left: 100px;
            }

            li {
                display: inline-block;
                margin-right: 30px;
                position: relative;
                font-size: 25px;
                font-weight: bold;
            }

            a {
                display: inline-block;
                color: rgb(158, 194, 198);
                text-decoration: none;
            }

            nav ul>li:hover>.submenu {
                display: block;
                width: 175px;
                background-color: rgb(255, 242, 215);
                padding: 0px;
                box-sizing: border-box;
                margin: 0;
                margin-top: 3px;
                border-radius: 10px;
            }

            .submenu{
                position: absolute;
                display: none;
            }

            .submenu li {
                display: block;
                margin: 0;
                border-top: 1px solid rgb(158, 194, 198);
                padding: 10px;
            }

            .submenu a {
                display: block;
                color: rgb(235, 154, 178);
                text-decoration: none;
                padding: 5px 0;
                font-size: 15px;
            }

            article {
                display: grid;
                grid-template-columns: 1fr 1fr 1fr;
                grid-template-rows: 1fr 1fr;
                margin: 3rem;
            }

            .container {
                margin: auto;
                width: 25rem;
                min-height: 30rem;
                margin-bottom: 3rem;
                border-radius: 2rem;
                background-color: rgb(255, 219, 218);
            }

            button {
                background-color: rgb(235, 154, 178);
                border: none;
                color: white;
                width: 5rem;
                height: 3rem;
                margin-top: 3rem;
                margin-left: 5rem;
                border-radius: 1rem;

            }
            
        </style>
    </head>
    <body>
        <nav>
            <h1>Online Entertainment</h1>
            <ul>
                <li><a href="favorites.jsp">My favorites</a></li>
                <li><a href="account.jsp">My account</a>
                    <ul class="submenu">
                        <li><a href="login.jsp">Login</a></li>
                        <li><a href="forgot-password.jsp">Forgot Password</a></li>
                        <li><a href="register.jsp">Registration</a></li>
                        <li><a href="logout.jsp">Logoff</a></li>
                        <li><a href="change-password.jsp">Change Password</a></li>
                        <li><a href="edit-profile.jsp">Edit Profile</a></li>
                    </ul>
                </li>
            </ul> 
        </nav>
        <article>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster1.jpg"/>
                    <jsp:param name="name" value="Video title 1"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster2.jpg"/>
                    <jsp:param name="name" value="Video title 2"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster3.jpg"/>
                    <jsp:param name="name" value="Video title 3"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster4.jpg"/>
                    <jsp:param name="name" value="Video title 4"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster5.jpg"/>
                    <jsp:param name="name" value="Video title 5"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
            <div class="container">
                <jsp:include page="item.jsp">
                    <jsp:param name="image" value="poster6.jpg"/>
                    <jsp:param name="name" value="Video title 6"/>
                </jsp:include>
                <button type="button">Like</button>
                <button type="button">Share</button>
            </div>
        </article>
    </body>
</html>
