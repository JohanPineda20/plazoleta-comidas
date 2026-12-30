## Proyecto Plazoleta Comidas

Este proyecto consiste en una solución de microservicios para la gestión de restaurantes y pedidos. Las APIs están desarrolladas en Java utilizando Spring Boot con arquitectura hexagonal con el plugin scaffold de Bancolombia y se comunican entre sí mediante REST.

Variables de entorno necesarias:
- JWT_SECRET_KEY: Clave secreta (Bytes aleatorios codificados en Base64) para la generación y validación de tokens JWT compartida entre los microservicios.
- DATASOURCE_URL: URL de conexión a la base de datos PostgreSQL.
- DATASOURCE_USERNAME: Nombre de usuario para la base de datos PostgreSQL.
- DATASOURCE_PASSWORD: Contraseña para la base de datos PostgreSQL.

Eliminar aws.endpoint o dejarlo vacío si se usará AWS real, de lo contrario dejarlo con el valor `http://localstack:4566` para usar localstack.

Ejecutar el comando `docker-compose up -d` para los servicios de SNS y DynamoDB con localstack.

Ejecutar las apis en orden: `ms-plazoleta-usuarios`, `ms-plazoleta-restaurantes`, `ms-plazoleta-notificaciones` y `ms-plazoleta-trazabilidad`.

Ejecutar el comando `docker logs -f localstack-plazoleta` para ver los logs de localstack y verificar que los servicios se levantaron correctamente.

Ejecutar el comando `docker exec -it localstack-plazoleta awslocal dynamodb scan --table-name trazabilidad-pedidos` para entrar al contenedor de localstack y ejecutar comando de dynamo para ver los registros de la tabla trazabilidad-pedidos.

Ejecutar el comando `docker compose down` para detener y eliminar los contenedores de Docker.