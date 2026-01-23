FROM eclipse-temurin:17-jre
LABEL authors="salaheddine"

WORKDIR app/

COPY target/emergency-0.0.1-SNAPSHOT.jar emergency-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "appointment-service-0.0.1-SNAPSHOT.jar","--spring.profiles.active=${ENV_PROFILE}"]