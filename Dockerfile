FROM eclipse-temurin:17-jdk

WORKDIR /app

# Копируем исходники
COPY src ./src

# Скачиваем драйвер PostgreSQL
RUN apt-get update && apt-get install -y wget curl
RUN wget -P /app https://jdbc.postgresql.org/download/postgresql-42.7.3.jar

# Создаём папку для скомпилированных файлов
RUN mkdir -p out

# Находим все Java файлы
RUN find src -name "*.java" > sources.txt

# Компилируем
RUN javac -cp ".:/app/postgresql-42.7.3.jar" -d out @sources.txt

# Запускаем
CMD ["java", "-cp", "out:/app/postgresql-42.7.3.jar", "org.lottery.Main"]