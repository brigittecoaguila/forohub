# ForoHub (Spring Boot + JWT)
API REST de ejemplo para un foro con autenticación JWT.

## Requisitos
- JDK 17+
- Maven 3.9+

## Ejecutar
```bash
mvn spring-boot:run
```
- App: `http://localhost:8080`
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:forodb`)

## Credenciales demo
- email: `user@forohub.com`
- password: `123456`

## Flujo de prueba
1) **Login** `POST /auth/login`
```json
{ "email":"user@forohub.com", "password":"123456" }
```
2) **Listar** `GET /topicos` con `Authorization: Bearer <token>`
3) **Crear** `POST /topicos`
```json
{ "titulo":"Nuevo tópico", "mensaje":"Contenido", "cursoId":1, "usuarioId":1 }
```
4) **Eliminar** `DELETE /topicos/{id}`
