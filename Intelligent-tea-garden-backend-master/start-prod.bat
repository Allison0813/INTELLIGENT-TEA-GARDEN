@echo off
mvn clean package -DskipTests
java -jar target/IntelligenceTeaGarden-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
