FROM openjdk:27-ea-21-slim

ARG APP_JAR=*.jar

#COPY ${APP_JAR} app.jar
COPY target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]

EXPOSE 8080
