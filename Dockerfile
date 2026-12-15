# ── Stage 1: Build with Maven (Java 21 matches pom.xml) ─────────────
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy pom.xml first for dependency caching
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build the fat JAR
COPY src ./src
RUN mvn clean package -DskipTests -q

# ── Stage 2: Run (non-Alpine image: multi-arch ARM64/AMD64) ──────────
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# Create the data directory for the SQLite database
RUN mkdir -p /app/data

# Copy the built fat JAR from the build stage
COPY --from=build /app/target/hospital-management-system-1.0-SNAPSHOT.jar /app/hms.jar

# Run the application
CMD ["java", "-jar", "/app/hms.jar"]
