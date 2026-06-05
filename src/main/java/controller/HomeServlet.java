package controller;

import dao.VideoDAO;
import entity.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    protected void doGet
    (
        HttpServletRequest request,
        HttpServletResponse response
    )

    throws ServletException, IOException {

        String pageParam =
        request.getParameter("page");

        int page = 1;

        if(pageParam != null){

            try{

                page =
                Integer.parseInt(pageParam);

            }catch(Exception e){

                page = 1;
            }
        }

        int pageSize = 6;

        VideoDAO dao =
        new VideoDAO();

        List<Video> videos =

        dao.findByPage(
        page,
        pageSize
        );

        int totalVideos =
        dao.countVideos();

        int totalPages =

        (int)Math.ceil(
        (double)totalVideos/pageSize
        );

        request.setAttribute(
        "videos",
        videos);

        request.setAttribute(
        "currentPage",
        page);

        request.setAttribute(
        "totalPages",
        totalPages);

        request.getRequestDispatcher(
        "/WEB-INF/views/home.jsp")
        .forward(request,response);
    }
}