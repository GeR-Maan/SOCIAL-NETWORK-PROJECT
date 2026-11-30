package tms.c42onl.socialnetworkproject.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tms.c42onl.socialnetworkproject.models.PublicUser;
import tms.c42onl.socialnetworkproject.services.SubscriptionFeedService;

import java.io.IOException;

@WebServlet("/subscriptions/feed")
public class SubscriptionFeedServlet extends HttpServlet {
    private SubscriptionFeedService subscriptionFeedService;

    @Override
    public void init() throws ServletException {
        subscriptionFeedService = (SubscriptionFeedService) getServletContext().getAttribute("subscriptionFeedService");
        if (subscriptionFeedService == null) {
            throw new ServletException("Не настроена загрузка ленты подписок");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PublicUser currentUser = (PublicUser) request.getAttribute("currentUser");
        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        response.setHeader("Cache-Control", "no-store");
        request.setAttribute("feed", subscriptionFeedService.getFeed(currentUser.getId()));
        request.getRequestDispatcher("/WEB-IN/views/subscription-feed.jsp").forward(request, response);
    }
}
