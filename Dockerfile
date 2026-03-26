# ═══════════════════════════════════════════════════════════
# Multi-Stage Dockerfile for Vehicle Registration System
# Stage 1: Build with Maven
# Stage 2: Run with lightweight JRE
# ═══════════════════════════════════════════════════════════

# ── STAGE 1: Build ──
FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder

LABEL maintainer="Divanshu Manchanda <25MCS0009@vit.ac.in>"
LABEL description="Vehicle Registration System - DevOps Project MACSE639"

WORKDIR /app

# Copy POM first (for dependency caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application & run tests
RUN mvn clean package -B

# ── STAGE 2: Run ──
FROM eclipse-temurin:17-jre-alpine AS runtime

WORKDIR /app

# Create a non-root user for security
RUN addgroup -S vrsgroup && adduser -S vrsuser -G vrsgroup

# Copy the built JAR from the builder stage
COPY --from=builder /app/target/vehicle-registration-system-2.0.0.jar app.jar

# Set ownership
RUN chown -R vrsuser:vrsgroup /app

# Switch to non-root user
USER vrsuser

# Expose port (if web features are added later)
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD java -version || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
