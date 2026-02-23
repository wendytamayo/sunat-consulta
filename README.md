# EXAMEN MID: SUNAT Consulta RUC

## Descripcion 
Consumo de API externa (SUNAT RUC Decolecta) con OpenFeign, manejo
de errores, persistencia JPA, relaciones, records y enums.

## Requisitos
- Java 17+
- PostgreSQL
- Maven
- IntelliJ IDEA

## 🚀 Cómo correr el proyecto

1. Clonar el repositorio:

```
git clone https://github.com/wendytamayo/sunat-consulta.git
cd sunat-consulta
```

2. Crear la base de datos PostgreSQL:
```
CREATE DATABASE sunat;
```

3. Configurar application.properties
```
spring.datasource.url=jdbc:postgresql://localhost:5432/sunat
spring.datasource.username=postgres
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

decolecta.token=sk_xxxxxxxxx
decolecta.base-url=https://api.decolecta.com
```

4. Ejecutar el proyecto
```
mvn spring-boot:run
```

##  Configurar Decolecta token

1. Registrarse en https://decolecta.com
2. Obtener el API Token.
3. Colocar el token en application.properties:
```
decolecta.token=sk_xxxxxxxxx
```

## Scripts de prueba

RUC valido:
GET http://localhost:8080/api/sunat/ruc/20601030013

RUC Invalido:
GET http://localhost:8080/api/sunat/ruc/123

## 📸  Evidencias 
RUC valido:
![RUC valido.png](evidencias/RUC%20valido.png)

RUC Invalido:
![RUC invalido.png](evidencias/RUC%20invalido.png)

## 🗄 Base de datos
Las tablas se generan automáticamente con:
```
spring.jpa.hibernate.ddl-auto=update
```