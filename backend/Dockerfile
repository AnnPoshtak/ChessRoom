FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY backend/gradlew backend/settings.gradle* backend/build.gradle* ./
COPY backend/gradle ./gradle
COPY backend/common-lib/build.gradle* ./common-lib/
COPY backend/game/build.gradle* ./game/

RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

COPY backend/ ./
RUN ./gradlew :game:bootJar -x test --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=build /app/game/build/libs/game-0.1.0.jar app.jar

EXPOSE 8000
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]