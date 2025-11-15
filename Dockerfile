# Runtime-only Dockerfile; build the JAR with Maven first
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/choufjob-api-0.0.1-SNAPSHOT.jar app.jar
ENV JAVA_OPTS="-Xms256m -Xmx512m"
EXPOSE 8080
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]