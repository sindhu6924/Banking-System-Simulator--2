FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/eurekaserver.jar eureka-server.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "eureka-server.jar"]
