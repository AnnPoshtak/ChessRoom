FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY backend/game/build/libs/game-0.1.0.jar app.jar
EXPOSE 8000
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]