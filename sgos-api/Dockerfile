# =====================================================================
# Build Stage - Maven + JDK 17
# =====================================================================
FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app

COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -DskipTests package

# =====================================================================
# Runtime Stage - JRE 17 enxuta e ajustada para 512 MB RAM (Render Free)
# =====================================================================
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/target/sgos-api-*.jar app.jar

ENV JAVA_TOOL_OPTIONS="-Xms96m -Xmx280m -XX:+UseSerialGC -XX:MaxMetaspaceSize=110m -Dfile.encoding=UTF-8"
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
