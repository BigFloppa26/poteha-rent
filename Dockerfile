FROM bellsoft/liberica-openjre-alpine:17

COPY target/rent-2025.06.jar backend.jar

ENTRYPOINT ["java", "-jar", "backend.jar"]