FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY backend/pom.xml .
COPY backend/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/teacher-archive-system-1.0.0.jar .
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "teacher-archive-system-1.0.0.jar"]
