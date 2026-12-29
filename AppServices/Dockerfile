FROM maven:3.9.9 AS build
WORKDIR /build
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:17
WORKDIR /app
COPY --from=build ./build/target/*.jar ./appservices.jar
ENTRYPOINT ["java", "-jar", "appservices.jar"]