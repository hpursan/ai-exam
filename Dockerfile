# Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app

# 1️⃣ Copy only pom.xml first to cache dependencies
COPY pom.xml ./
RUN mvn dependency:go-offline -B

# 2️⃣ Copy source code separately
COPY src ./src

# 3️⃣ Build the project
RUN mvn clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/target/ai-exam-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 9090
ENTRYPOINT ["java","-jar","app.jar"]
