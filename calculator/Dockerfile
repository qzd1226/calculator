# stage 1: build with Maven
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
# 缓存依赖
RUN mvn -B -DskipTests dependency:go-offline

RUN mvn -B -DskipTests package

# stage 2: runtime
FROM eclipse-temurin:17-jre
WORKDIR /app
# 从构建阶段拷贝 jar
COPY --from=build /workspace/target/calculator-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
