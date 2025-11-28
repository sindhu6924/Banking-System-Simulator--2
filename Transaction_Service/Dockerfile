FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/transactionservice.jar transaction-service.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "transaction-service.jar"]
