FROM maven:3.8.6-eclipse-temurin-17 AS build_container
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Debugging step: Check if JAR exists
RUN ls -la /app/target

FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Fix path issue: Ensure the JAR file exists
COPY --from=build_container /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
