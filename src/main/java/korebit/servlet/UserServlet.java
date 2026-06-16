package korebit.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import korebit.model.User;
import korebit.repository.UserRepository;

import java.io.IOException;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        UserRepository repository =
                new UserRepository();

        try {

            String action =
                    req.getParameter("action");

            if ("edit".equals(action)) {

                int id =
                        Integer.parseInt(
                                req.getParameter("id"));

                repository.findById(id)
                        .ifPresent(user ->
                                req.setAttribute(
                                        "userToEdit",
                                        user));
            }

            req.setAttribute(
                    "users",
                    repository.getAll());

            req.getRequestDispatcher(
                            "/WEB-INF/users.jsp")
                    .forward(req, resp);

        } finally {
            repository.close();
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        UserRepository repository =
                new UserRepository();

        try {

            String action =
                    req.getParameter("action");

            if ("create".equals(action)) {

                User user = new User();

                user.setName(
                        req.getParameter("name"));

                user.setNumberPhone(
                        req.getParameter("phone"));

                repository.save(user);
            }

            else if ("update".equals(action)) {

                User user = new User();

                user.setId(
                        Integer.parseInt(
                                req.getParameter("id")));

                user.setName(
                        req.getParameter("name"));

                user.setNumberPhone(
                        req.getParameter("phone"));

                repository.update(user);
            }

            else if ("delete".equals(action)) {

                int id =
                        Integer.parseInt(
                                req.getParameter("id"));

                repository.findById(id)
                        .ifPresent(repository::delete);
            }

        } finally {
            repository.close();
        }

        resp.sendRedirect("users");
    }
}