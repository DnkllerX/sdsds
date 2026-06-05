package controller;

import dao.FavoriteDAO;
import entity.User;
import entity.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/favorites")
public class FavoriteServlet extends HttpServlet {

    protected void doGet
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        HttpSession session =
        request.getSession();

        User user =
        (User)
        session.getAttribute("user");

        if(user == null){

            response.sendRedirect(
            request.getContextPath()
            + "/login");

            return;
        }

        FavoriteDAO dao =
        new FavoriteDAO();

        List<Video> list =

        dao.getFavoriteVideos(
        user.getId());

        request.setAttribute(
        "videos",
        list);

        request.getRequestDispatcher(
        "/WEB-INF/views/favorite.jsp")
        .forward(request,response);
    }
}