
FROM tomcat:9.0-jdk8-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

WORKDIR /app

COPY frontend ./frontend
COPY WEB-INF ./WEB-INF

# Compile all Java servlet files
RUN javac -cp "WEB-INF/classes:WEB-INF/lib/*:/usr/local/tomcat/lib/servlet-api.jar" \
    -d WEB-INF/classes \
    $(find WEB-INF/classes -name "*.java")

# Copy application into Tomcat
RUN mkdir -p /usr/local/tomcat/webapps/EwasteProject && \
    cp -r frontend WEB-INF /usr/local/tomcat/webapps/EwasteProject/

EXPOSE 8080

CMD ["catalina.sh", "run"]
