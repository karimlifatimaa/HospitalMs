# Stage 1: Build the application using a builder image
FROM gradle:8.7.0-jdk17-alpine AS builder

WORKDIR /app
COPY build.gradle settings.gradle ./
COPY src ./src

# Build the application, creating the executable JAR
RUN gradle build --no-daemon -x test

# Stage 2: Create the final, smaller runtime image
FROM eclipse-temurin:17-jre-focal

WORKDIR /app
# Copy the built JAR from the builder stage
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose the port the application runs on
EXPOSE 8081

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]