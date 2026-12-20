FROM docker.io/library/eclipse-temurin:17-jre-alpine
LABEL org.opencontainers.image.source="https://github.com/KOSYSH/spring-kubernetes"
ARG RELEASE=1.0
ENV LAB_RELEASE=$RELEASE
COPY target/lab16.jar /app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
