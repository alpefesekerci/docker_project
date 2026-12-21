# JAR dosyasını derlemek için Maven ve JDK 17 kullan.
FROM maven:3.9-eclipse-temurin-17 AS builder

# Derleme dosyalarını tek dizinde topla.
WORKDIR /build

# Maven bağımlılıklarını ve proje ayarlarını tanımlayan dosyayı al.
COPY pom.xml .

# Yalnızca kaynak kodunu ve uygulama kaynaklarını kopyala.
COPY src/ src/

# Testleri çalıştır ve Spring Boot JAR dosyasını üret.
RUN mvn -B -ntp package

# Çalışma imajını küçük tutmak için Alpine tabanlı JRE 17 kullan.
FROM eclipse-temurin:17-jre-alpine

# Uygulamayı kendi dizininde çalıştır.
WORKDIR /app

# Derleme aşamasından yalnızca çalıştırılabilir JAR dosyasını al.
COPY --from=builder /build/target/*.jar app.jar

# Java işlemini root yetkisi olmadan çalıştır.
USER 10001:10001

# Spring Boot'un dinlediği konteyner portunu belirt.
EXPOSE 8080

# Konteyner başladığında uygulamayı çalıştır.
ENTRYPOINT ["java", "-jar", "app.jar"]
