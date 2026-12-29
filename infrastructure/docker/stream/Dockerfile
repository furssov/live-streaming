FROM amazoncorretto:25-alpine

WORKDIR /app

ARG source_jar

COPY ${source_jar} app.jar

USER nobody

ENTRYPOINT ["java", "-jar", "app.jar"]


