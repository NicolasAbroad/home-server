# Maven build
FROM maven:3.9.14-eclipse-temurin-25-alpine AS builder
WORKDIR /build
COPY pom.xml .
COPY src ./src
#RUN mvn dependency:go-offline
RUN mvn clean package -DskipTests

# Run with tomcat
FROM tomcat:11.0.18-jre25-temurin-noble
# sox provides the "play" command used to generate noise (ALSA output)
RUN apt-get update \
    && apt-get install -y --no-install-recommends sox alsa-utils \
    && rm -rf /var/lib/apt/lists/*
WORKDIR $CATALINA_HOME/webapps
RUN rm -rf ROOT
COPY --from=builder /build/target/*.war ./ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
