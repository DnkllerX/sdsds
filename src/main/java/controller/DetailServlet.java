package controller;

import dao.VideoDAO;
import entity.Video;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {

    private final VideoDAO dao =
            new VideoDAO();

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id")
                );

        HttpSession session =
                req.getSession();

        session.setMaxInactiveInterval(
                30 * 60
        );

        String viewed =
                (String)
                        session.getAttribute(
                                "viewed"
                        );

        if(viewed == null ||
                !viewed.contains(id + "")) {

            dao.increaseViews(id);

            viewed =
                    viewed == null
                            ? id + "-"
                            : viewed + id + "-";

            session.setAttribute(
                    "viewed",
                    viewed
            );
        }

        Video video =
                dao.findById(id);

        req.setAttribute(
                "video",
                video
        );

        req.getRequestDispatcher(
                "/WEB-INF/views/detail.jsp"
        ).forward(req, resp);
    }
}