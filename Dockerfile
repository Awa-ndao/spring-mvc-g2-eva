# Étape 1 : build du projet avec Maven
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : conteneur final avec Tomcat 9
FROM tomcat:9.0-jdk21
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/gestion_g2_spring_mvc.war
EXPOSE 8080
CMD ["catalina.sh", "run"]