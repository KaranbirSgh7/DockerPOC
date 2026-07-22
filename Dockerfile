FROM openjdk:22-jdk
LABEL authors="karan"

COPY /target/StudentApp.jar .

ENTRYPOINT ["java","-jar","StudentApp.jar"]