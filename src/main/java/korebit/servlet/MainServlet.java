package korebit.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

@WebServlet(name = "MainServlet", urlPatterns = {"/main"})
public class MainServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("Inside MainServlet: Handling GET request from " + request.getRemoteAddr());

        Optional<?> parameter = Optional.ofNullable(request.getParameter("param"));
        parameter.ifPresent(value -> System.out.println("Received parameter: " + value));

        System.out.println("Received GET request at " + request.getRequestURI());

        response.setContentType("text/html");
        response.getWriter().println("<html><body><h1>Welcome to Galdora!</h1></body></html>");

        System.out.println("Finished handling GET request from " + request.getRemoteAddr());
    }
}
