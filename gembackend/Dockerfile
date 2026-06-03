FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN apt-get update && apt-get install -y maven

RUN mvn clean package -DskipTests

EXPOSE 8081

ENTRYPOINT ["java","-jar","target/gembackend-0.0.1-SNAPSHOT.jar"]