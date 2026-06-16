package korebit.listener;

import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;

import java.util.Optional;

@WebListener
public class MainListener implements ServletRequestListener {

    @Override
    public void requestInitialized(jakarta.servlet.ServletRequestEvent sre) {
        System.out.println("Request initialized: " + sre.getServletRequest().getRemoteAddr());

        Optional<?> parameter = Optional.ofNullable(sre.getServletRequest().getParameter("param"));
        parameter.ifPresent(value -> System.out.println("Received parameter: " + value));
        System.out.println("Request initialized: " + sre.getServletRequest().getRemoteAddr());
        System.out.println("Request created at: " + sre.getServletRequest().getAttribute("javax.servlet.request.start_time"));

        System.out.println("Request finished processing: " + sre.getServletRequest().getRemoteAddr());
    }

    @Override
    public void requestDestroyed(jakarta.servlet.ServletRequestEvent sre) {
        System.out.println("Request destroyed: " + sre.getServletRequest().getRemoteAddr());
    }
}
