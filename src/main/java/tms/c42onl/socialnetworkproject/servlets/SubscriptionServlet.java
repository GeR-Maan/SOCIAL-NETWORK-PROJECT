package tms.c42onl.socialnetworkproject.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tms.c42onl.socialnetworkproject.config.JDBCManager;
import tms.c42onl.socialnetworkproject.models.PublicUser;
import tms.c42onl.socialnetworkproject.service.SubscriptionService;
import tms.c42onl.socialnetworkproject.services.UserService;
import tms.c42onl.socialnetworkproject.storages.JbdcUserStorage;

import java.io.IOException;

@WebServlet("/subscriptions/toggle")
public class SubscriptionServlet extends HttpServlet {
    private SubscriptionService subscriptionService;
    private UserService userService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.subscriptionService = (SubscriptionService) getServletContext().getAttribute("subscriptionService");
        JDBCManager jdbcManager = (JDBCManager) getServletContext().getAttribute("connection");
        if (subscriptionService == null || jdbcManager == null) {
            throw new ServletException("Не настроена обработка подписок");
        }
        this.userService = new UserService(new JbdcUserStorage(jdbcManager));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PublicUser currentUser = (PublicUser) request.getAttribute("currentUser");
        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Long subscriberId = currentUser.getId();

        String authorIdStr = request.getParameter("authorId");
        String action = request.getParameter("action");

        if (authorIdStr == null || authorIdStr.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Не указан ID автора");
            return;
        }

        long authorId;
        try {
            authorId = Long.parseLong(authorIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Некорректный ID автора");
            return;
        }
        if (authorId <= 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID автора должен быть положительным");
            return;
        }
        if (userService.getPublicUserById(authorId) == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Пользователь не найден");
            return;
        }

        try {
            if ("subscribe".equals(action)) {
                subscriptionService.subscribe(subscriberId, authorId);
            } else if ("unsubscribe".equals(action)) {
                subscriptionService.unsubscribe(subscriberId, authorId);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Неизвестное действие");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/profile?id=" + authorId);

        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (IllegalStateException e) {
            response.sendError(HttpServletResponse.SC_CONFLICT, e.getMessage());
        }
    }
}
