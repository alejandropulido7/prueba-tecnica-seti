# ===== Stage 1: Build =====
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

# Copiar gradle wrapper
COPY gradlew .
COPY gradle ./gradle
RUN chmod +x gradlew

# Copiar archivos de configuración primero para cache
COPY build.gradle settings.gradle ./

# Descargar dependencias
RUN ./gradlew build || true

# Copiar el resto del código
COPY . .

# Construir JAR
RUN ./gradlew clean build

# ===== Stage 2: Run =====
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copiar JAR desde el stage builder
COPY --from=builder /app/build/libs/*.jar app.jar

# Variables de entorno
ENV API_URL="https://seti-xml-mock.free.beeceptor.com/api/envio"

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
