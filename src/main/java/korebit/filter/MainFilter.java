package korebit.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.annotation.WebFilter;

import java.util.Optional;

@WebFilter
public class MainFilter implements Filter {

    @Override
    public void doFilter(jakarta.servlet.ServletRequest request, jakarta.servlet.ServletResponse response,
                         jakarta.servlet.FilterChain chain) throws java.io.IOException, jakarta.servlet.ServletException {
        System.out.println("MainFilter: Processing request from " + request.getRemoteAddr());

        System.out.println("Filtering request from: " + request.getRemoteAddr());

        System.out.println("Intercepted request at: " + request.getAttribute("javax.servlet.request.start_time"));

        Optional<?> parameter = Optional.ofNullable(request.getParameter("param"));
        parameter.ifPresent(value -> System.out.println("Received parameter: " + value));

        chain.doFilter(request, response);

        System.out.println("Finished processing request from: " + request.getRemoteAddr());
    }
}
