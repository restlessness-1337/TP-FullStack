# Dockerfile pour l'application Spring Boot
FROM openjdk:17-jdk-slim

# Définir le répertoire de travail
WORKDIR /app

# Copier le fichier pom.xml
COPY pom.xml .

# Copier le wrapper Maven (Windows)
COPY mvnw.cmd .
COPY .mvn .mvn

# Installer Maven pour Linux
RUN apt-get update && apt-get install -y maven

# Télécharger les dépendances
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src src

# Compiler l'application
RUN mvn clean package -DskipTests -Dmaven.test.skip=true

# Exposer le port
EXPOSE 8081

# Commande de démarrage
CMD ["java", "-jar", "target/SpringDataRest-0.0.1-SNAPSHOT.jar"]
