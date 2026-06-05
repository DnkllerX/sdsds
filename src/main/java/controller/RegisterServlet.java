package controller;

import dao.UserDAO;
import entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	
    protected void doGet
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        request.getRequestDispatcher(
        "/WEB-INF/views/register.jsp")
        .forward(request,response);
    }

    protected void doPost
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        User u = new User();

        u.setFullname(
        request.getParameter("fullname"));

        u.setEmail(
        request.getParameter("email"));

        u.setPassword(
        request.getParameter("password"));

        UserDAO dao =
        new UserDAO();

        boolean check =
        dao.register(u);

        if(check){

            response.sendRedirect(
            request.getContextPath()
            + "/login");

        }else{

            response.sendRedirect(
            request.getContextPath()
            + "/register");
        }
    }
}