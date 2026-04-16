# Maven aur Java 17 ka use karke project build karein (Bina tests ke)
FROM maven:3.8.5-openjdk-17 AS build
COPY . .
RUN mvn clean package -DskipTests

# Jar file ko run karein
FROM openjdk:17.0.1-jdk-slim
# Dhyan dein: Agar aapki jar file ka naam 'Mobile-0.0.1-SNAPSHOT.jar' nahi hai, toh ise change kar lein
COPY --from=build /target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]