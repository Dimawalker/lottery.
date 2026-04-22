package org.lottery;

import org.lottery.config.DatabaseConfig;
import org.lottery.config.LotteryModule;
import org.lottery.service.AppRouter;

public class Main {

    public static void main(String[] args) throws Exception {
        // Берём настройки из переменных окружения (из docker-compose)
        String dbUrl = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/lottery");
        String dbUser = System.getenv().getOrDefault("DB_USER", "postgres");
        String dbPassword = System.getenv().getOrDefault("DB_PASSWORD", "postgres");

        System.out.println("Подключение к БД: " + dbUrl);

        DatabaseConfig dbConfig = new DatabaseConfig(dbUrl, dbUser, dbPassword);
        LotteryModule module = new LotteryModule(dbConfig);
        AppRouter router = new AppRouter(8080, module);

        router.start();
        System.out.println("Сервер запущен на порту 8080");
    }
}