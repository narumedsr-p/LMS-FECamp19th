# docker build --platform linux/amd64 -t fecamp-backend:latest .

# Stage 1 - Build
# Image Maven + Java JDK 22
FROM maven:4.0.0-rc-5-amazoncorretto-25-al2023 AS build
WORKDIR /app
# WORKDIR /app = mkdir /app && cd /app
# Pre download Dependencies (Cache Optimization)
COPY pom.xml .
RUN mvn dependency:go-offline -B
# Copy Source Code and Build without Testing
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2 - Run
# Base Image (Only JDK)
FROM amazoncorretto:25-al2023-headless
WORKDIR /app
# Copy .jar from first stage
COPY --from=build /app/target/*.jar app.jar
# Config Environment
ENV SPRING_PROFILES_ACTIVE=dev
EXPOSE 8000
# Run Server
ENTRYPOINT ["java", "-jar", "app.jar"]
