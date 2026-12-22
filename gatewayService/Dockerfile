# 1. Builder : compile le code et produit le JAR
FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# 2. Runtime : exécute uniquement le JAR issu du builder
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/gateway-service.jar /app/gateway-service.jar
EXPOSE 8888
ENTRYPOINT ["java","-jar","/app/gateway-service.jar"]
