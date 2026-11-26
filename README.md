# Sistema de alquileres API

API REST en Java 21, Spring Boot y PostgreSQL para administrar clientes, alquileres, gastos y recibos. La interfaz está en el [repositorio Angular](https://github.com/PaoloPelaezVillanueva/falquiler-frontend).

## Ejecutar en local

1. Crea una base PostgreSQL local vacía. Usa datos ficticios para la prueba.
2. Define las variables de entorno indicadas abajo y ejecuta `sh ./mvnw spring-boot:run` en Linux/macOS o `mvnw.cmd spring-boot:run` en Windows. Hibernate crea las tablas en la base vacía.
3. Comprueba la API con `GET http://localhost:8080/api/auth/health`. La respuesta esperada es `{"estado":"disponible"}`.
4. Inicia el frontend con su [guía local](https://github.com/PaoloPelaezVillanueva/falquiler-frontend#ejecutar-en-local) y accede con las credenciales que definiste.

| Variable | Valor para desarrollo |
| --- | --- |
| `DATABASE_URL` | URL JDBC, por ejemplo `jdbc:postgresql://localhost:5432/alquileres` |
| `DATABASE_USERNAME` | Usuario PostgreSQL local |
| `DATABASE_PASSWORD` | Contraseña del usuario PostgreSQL |
| `APP_ADMIN_USERNAME` | Nombre de usuario local elegido para el administrador |
| `APP_ADMIN_PASSWORD_HASH` | Hash BCrypt de una contraseña local elegida por ti. Ejecuta `htpasswd -nB usuario-local`, introduce la contraseña cuando se solicite y conserva la parte posterior a los dos puntos. |
| `APP_ALLOWED_ORIGINS` | `http://localhost:4200` |

Los archivos de `database/migrations/` registran cambios para bases existentes. Revisa el estado y respalda la base antes de aplicarlos. Para comprobar el flujo en una base vacía, inicia sesión, crea un cliente ficticio y abre el módulo de alquileres.
