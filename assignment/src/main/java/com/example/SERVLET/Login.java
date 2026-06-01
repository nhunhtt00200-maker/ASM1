package com.example.SERVLET;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.example.DAO.UserDAO;
import com.example.MODEL.User;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/login")
public class Login extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws javax.servlet.ServletException, java.io.IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String idUser = request.getParameter("username"); 
        String passUser = request.getParameter("password");

        Map<String, String> errors = new HashMap<>();

        if (idUser == null || idUser.trim().isEmpty()) {
            errors.put("username", "Tài khoản không được để trống!");
        }

        if (passUser == null || passUser.trim().isEmpty()) {
            errors.put("password", "Mật khẩu không được để trống!");
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            UserDAO dao = new UserDAO();
            User user = dao.findById(idUser.trim());

            if (user != null && user.getPassword().equals(passUser)) {
                HttpSession session = request.getSession();
                session.setAttribute("currentUser", user);
                response.sendRedirect(request.getContextPath() + "/home");
            } else {
                errors.put("loginFailed", "Sai tài khoản hoặc mật khẩu!");
                request.setAttribute("errors", errors);
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        }
    }
}
