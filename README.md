## Probar la aplicación con Docker
- Compilar el proyecto para generar el JAR que va a ser utilizado en el docker-compose
- Con docker-compose se levanta una imagen de la BD en mysql e inserta datos de prueba y una imagen de la API.
- Se incluye una colección de postman en el root del proyecto.

```bash

  mvn clean package -DskipTests

  docker-compose up --build -d
```
