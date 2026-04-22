package org.lottery.service;

import com.sun.net.httpserver.HttpServer;
import org.lottery.config.LotteryModule;

import java.net.InetSocketAddress;

public class AppRouter {

    private final HttpServer server;

    public AppRouter(int port, LotteryModule module) throws Exception {
        this.server = HttpServer.create(new InetSocketAddress(port), 0);

        // Регистрируем обработчики
        server.createContext("/draws/active", module.getDrawController());
        server.createContext("/draws/", module.getTicketController());

        server.setExecutor(null);
    }

    public void start() {
        server.start();
        System.out.println("Сервер запущен на порту 8080");
    }

    public void stop() {
        server.stop(0);
    }
}