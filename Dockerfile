FROM amd64/amazoncorretto:17

WORKDIR /app

COPY target/MoroccoCraft-0.0.1-SNAPSHOT-shaded.jar app.jar

EXPOSE 8082

CMD ["java", "-jar", "app.jar"]