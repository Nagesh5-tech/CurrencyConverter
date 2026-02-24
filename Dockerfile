# Use lightweight Java image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy jar into container
COPY target/*.jar app.jar

# Expose app port
EXPOSE 9090

# Run the application
ENTRYPOINT ["java","-jar","app.jar"]
