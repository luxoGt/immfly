FROM eclipse-temurin:21
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} immfly.jar
ENTRYPOINT ["java","-jar","/immfly.jar"]
