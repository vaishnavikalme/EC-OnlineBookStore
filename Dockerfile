# Use official OpenJDK image as base
FROM eclipse-temurin:21-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy the jar file to the container
COPY target/my-springboot-OnlineBookStore.jar OnlineBookStore.jar

# Expose port the app runs on
EXPOSE 9093

# Command to run the jar
ENTRYPOINT ["java","-jar","OnlineBookStore.jar"]