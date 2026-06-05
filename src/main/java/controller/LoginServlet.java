package controller;

import dao.UserDAO;
import entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doGet
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        request.getRequestDispatcher(
        "/WEB-INF/views/login.jsp")
        .forward(request,response);
    }

    protected void doPost
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        String email =
        request.getParameter("email");

        String password =
        request.getParameter("password");

        UserDAO dao =
        new UserDAO();

        User user =
        dao.login(email,password);

        if(user != null){

            HttpSession session =
            request.getSession();

            session.setAttribute(
            "user",
            user);

            session.setMaxInactiveInterval(
            30*60
            );

            response.sendRedirect(
            request.getContextPath()
            + "/home");

        }else{

            response.sendRedirect(
            request.getContextPath()
            + "/login");
        }
    }
}