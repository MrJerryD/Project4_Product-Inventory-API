FROM openjdk:27-ea-21-slim

ARG PRODUCT_JAR=*.jar

COPY ${PRODUCT_JAR} product-app.jar

ENTRYPOINT ["java", "-jar", "product-app.jar"]

EXPOSE 8080
