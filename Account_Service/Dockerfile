FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/Account_Service-0.0.1-SNAPSHOT.jar account-service.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "account-service.jar"]
