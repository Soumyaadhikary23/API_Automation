# ---------- Stage 1 : Build project ----------
FROM maven:3.9.9-eclipse-temurin-17 AS builder

# Maintainer information
LABEL maintainer="Siddhant Bhawnani <siddhant.bhawnani@rebelfoods.com>"

# Set working directory
ENV HOME=/usr/share/eatsure-api.qa-automation
WORKDIR $HOME

# Copy project files
COPY . .

# Download Maven dependencies (speeds up builds)
RUN mvn -B dependency:resolve

# Install Maven (not included in this image)
RUN apt-get update && \
    apt-get install -y maven && \
    rm -rf /var/lib/apt/lists/*

# Set working directory
ENV HOME=/usr/share/eatsure-api.qa-automation
WORKDIR $HOME

# Copy project from builder stage
COPY --from=builder $HOME $HOME

# Default command to run automation tests
CMD mvn test -P${GROUP} -Denvironment=${ENVIRONMENT}