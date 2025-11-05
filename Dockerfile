# Start from OpenJDK 11 base image
FROM openjdk:11-jdk-slim

# Set environment variables
ENV JAVA_OPTS=""

# Create app directory
WORKDIR /app

# Copy the jar file (assuming target jar name)
COPY target/hospital-management-backend-1.0.0.jar app.jar

# Expose port 8081
EXPOSE 8081

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
