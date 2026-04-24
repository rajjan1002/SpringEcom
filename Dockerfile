FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/SpringEcom.jar app.jar

CMD ["java", "-jar", "app.jar"]