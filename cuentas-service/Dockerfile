# Contexto de build: raíz del repositorio (ver docker-compose.yml)
FROM gradle:8.11.1-jdk21 AS build
WORKDIR /workspace
COPY . .
RUN gradle :cuentas-service:bootJar -x test --no-daemon

FROM eclipse-temurin:21-jre-alpine
RUN addgroup -S app && adduser -S app -G app
WORKDIR /app
COPY --from=build /workspace/cuentas-service/build/libs/*.jar app.jar
USER app
EXPOSE 8082
HEALTHCHECK --interval=15s --timeout=5s --start-period=60s --retries=6 \
  CMD wget -qO- http://localhost:8082/actuator/health || exit 1
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
