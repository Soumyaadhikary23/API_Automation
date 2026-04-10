# ---------- Base Image ----------
FROM maven:3.9.9-eclipse-temurin-17

# Maintainer info
LABEL maintainer="Siddhant Bhawnani <siddhant.bhawnani@rebelfoods.com>"

# Set working directory
WORKDIR /app

# Create Maven local repo folder
RUN mkdir -p /app/.m2/repository

# Give permissions
RUN chmod -R 777 /app/.m2

# Copy project files
COPY . .

# Download dependencies (faster builds)
RUN mvn -B dependency:resolve

# Default command
CMD mvn clean test \
  -Dmaven.test.failure.ignore=true \
  -Dmaven.repo.local=/app/.m2/repository \
  -Dgroups=${GROUP} \
  -Denvironment=${ENVIRONMENT}