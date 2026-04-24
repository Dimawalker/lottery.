package org.lottery;

import io.javalin.Javalin;
import org.lottery.controller.AuthController;
import org.lottery.controller.DrawController;
import org.lottery.controller.TicketController;

public class AppRouter {

    private final Javalin app;
    private final AuthController authController;
    private final DrawController drawController;
    private final TicketController ticketController;

    public AppRouter(AuthController authController,
                     DrawController drawController,
                     TicketController ticketController) {
        this.authController = authController;
        this.drawController = drawController;
        this.ticketController = ticketController;
        this.app = Javalin.create(config -> {
            config.json.setToJsonMapper(mapper -> {
                // настройка JSON маппера
                return com.fasterxml.jackson.databind.ObjectMapper::writeValueAsString;
            });
        });
    }

    public void start(int port) {
        // Auth endpoints
        app.post("/auth/register", authController::register);
        app.post("/auth/login", authController::login);
        app.get("/auth/verify", authController::verify);


        app.get("/draws/active", drawController::getActiveDraws);
        app.post("/draws/{drawId}/tickets", ticketController::purchaseTicket);

        app.start(port);
        System.out.println("Сервер запущен на порту " + port);
    }

    public void stop() {
        app.stop();
    }
}