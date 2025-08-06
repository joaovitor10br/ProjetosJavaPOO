FROM openjdk:21
WORKDIR /usr/src/Teste
COPY . .
RUN javac Teste.java
CMD ["java", "Teste"]
