# ---------- Base Image ----------
FROM maven:3.9.9-eclipse-temurin-17

# Maintainer info
LABEL maintainer="Siddhant Bhawnani <siddhant.bhawnani@rebelfoods.com>"

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Download dependencies (faster builds)
RUN mvn -B dependency:resolve

# Default command
CMD mvn clean test -Dgroups=${GROUP} -Denvironment=${ENVIRONMENT}