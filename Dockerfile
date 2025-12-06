# Use a slim OpenJDK base image for a smaller image size
FROM amazoncorretto:21-alpine-jdk

# Set the working directory inside the container
WORKDIR /app

# Copy the built JAR file from your target directory into the container
# Replace 'your-application-name.jar' with the actual name of your JAR file
COPY target/employee-api-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your Spring Boot application listens on (default is 8080)
EXPOSE 8080

# Define the command to run your Spring Boot application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]