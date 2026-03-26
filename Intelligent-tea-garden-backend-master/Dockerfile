FROM maven:3.5-jdk-8-alpine as builder

WORKDIR /app
COPY pom.xml .
COPY src ./src

COPY target ./target

CMD ["java","-jar","/app/target/IntelligenceTeaGarden-backend-0.0.1-SNAPSHOT.jar","--spring.profiles.active=prod"]