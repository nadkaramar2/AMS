FROM adoptopenjdk/openjdk11-openj9
ENV APP_HOME=/usr/app/
WORKDIR ${APP_HOME}
COPY target/*.jar app.jar

EXPOSE 5457
CMD ["java","-jar","app.jar"]
