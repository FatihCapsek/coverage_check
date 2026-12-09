# Sağlık Sigortası Teminat Kontrolü

Bir poliçe için "bu işlem karşılanır mı, ne kadarını sigorta öder" sorusuna cevap veren küçük bir Spring Boot servisi. 

## Çalıştırma

```bash
./mvnw spring-boot:run
```

Java 21, Spring Boot, JPA ve H2 (bellek içi) database kullanıyor.

## Endpoint

```
GET /policies/{id}/coverage?amount=1000&date=2026-12-08
```

`date` opsiyonel, verilmezse bugün kullanılır. Örnek:

```bash
curl.exe "http://localhost:8080/policies/1/coverage?amount=1000&date=2026-12-08"
```

