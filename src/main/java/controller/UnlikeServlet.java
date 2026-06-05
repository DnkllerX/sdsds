package controller;

import dao.FavoriteDAO;
import entity.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/unlike")
public class UnlikeServlet extends HttpServlet {

    protected void doGet
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws IOException {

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

        int videoId =
        Integer.parseInt(
        request.getParameter("id"));

        FavoriteDAO dao =
        new FavoriteDAO();

        dao.unlikeVideo(
        user.getId(),
        videoId);

        response.sendRedirect(
        request.getContextPath()
        + "/favorites");
    }
}