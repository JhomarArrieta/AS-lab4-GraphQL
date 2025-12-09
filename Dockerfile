# Etapa 1: Construcción (Build)
# Usamos una imagen de Maven con Java 17 (Estándar para Spring Boot 3)
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Empaquetamos el jar saltando los tests para agilizar
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run)
# Usamos una imagen ligera de Java para correr la app
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
# Copiamos el jar generado en la etapa anterior.
# NOTA: Asegúrate que el nombre 'graphqlbank' coincida con el <artifactId> de tu pom.xml.
# Si tu artifactId es diferente, ajusta el nombre aquí.
COPY --from=build /app/target/creditosonline-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]