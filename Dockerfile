FROM alpine/java:17-jdk

EXPOSE 8081

ADD target/conditional-0.0.1-SNAPSHOT.jar myapp.jar

ENTRYPOINT ["java", "-jar", "/myapp.jar"]