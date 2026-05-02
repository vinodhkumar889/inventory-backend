# Use Java 17
FROM openjdk:17-jdk-slim

# Copy project files
COPY . /app
WORKDIR /app

# Build the project
RUN apt-get update && apt-get install -y maven
RUN mvn clean package -DskipTests

# Run the jar
CMD ["java", "-jar", "target/inventory-0.0.1-SNAPSHOT.jar"]