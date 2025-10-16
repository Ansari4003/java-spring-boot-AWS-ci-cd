FROM openjdk:21
WORKDIR /app
COPY ./target/cicdtask.jar /app
EXPOSE 8080
CMD ["java","-jar","product-jar.jar"]