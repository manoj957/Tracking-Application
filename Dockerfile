# Stage 1: Build the application
FROM eclipse-temurin:21-jdk-alpine as builder

# Set Working Directory
WORKDIR /app

# Install the Maven
Run apk add --no-cache maven

# Copy Project files
COPY pom.xml .
COPY src ./src

# Download dependencies and build the applications
RUN mvn dependency:go-offline clean package -DskipTests=true

# Stage 2: Create the runtime image
FROM eclipse-temurin:21-jdk-alpine

# Set Working Directory
WORKDIR /app

# Copy Project files
COPY --from=builder /app/target/*.jar tracking.jar

# Expose the port your app runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-Duser.timezone=UTC", "-jar", "tracking.jar"]