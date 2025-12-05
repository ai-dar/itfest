FROM gradle:8-jdk21 AS build
WORKDIR /workspace

COPY . .

RUN if [ -f gradlew ]; then chmod +x gradlew; fi

RUN if [ -f gradlew ]; then ./gradlew bootJar --no-daemon ; else gradle bootJar --no-daemon ; fi

FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /workspace/build/libs/*.jar app.jar

EXPOSE 8080
ENV JAVA_OPTS=""

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
