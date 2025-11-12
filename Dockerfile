# Imagem do JDK 21
FROM eclipse-temurin:21-jdk

# Criando pasta da aplicação
WORKDIR /app

# Copiando tudo para dentro do container
COPY . .

# Dando permissão ao Maven Wrapper
RUN chmod +x mvnw

# Build do projeto
RUN ./mvnw -B clean package -DskipTests

# Expondo a porta da aplicação
EXPOSE 8080

# Executando o JAR gerado
CMD ["java", "-jar", "target/RefazendoDesafio03-0.0.1-SNAPSHOT.jar"]
