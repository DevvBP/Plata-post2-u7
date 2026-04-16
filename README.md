# Módulo de Productos - Arquitectura Hexagonal (Ports & Adapters)

Este proyecto es el Laboratorio de la Unidad 7 (Post-Contenido 2), enfocado en implementar un "Sistema de Gestión de Productos" utilizando el patrón de diseño Arquitectura Hexagonal (también conocida como Ports & Adapters) sobre Java 17 y Spring Boot 3.x.

## Diseño Estricto y Pureza de Dominio

La característica fundamental de este proyecto es la **separación estricta de responsabilidades**. Toda la lógica de negocio se concentra exclusivamente en la capa de **Dominio (`domain`)**, manteniéndola agnóstica a la infraestructura.

### 1. Capa de Dominio (Domain)
- **Modelos Puros:** Las entidades de dominio, como `Producto`, **no utilizan anotaciones de persistencia (como `@Entity` o `@Table`)** ni dependen de bibliotecas externas (0 imports de `org.springframework` o `jakarta.persistence`). Las validaciones de negocio están dentro de estos modelos (ej: reducción de stock y verificaciones de cantidades válidas, lanzando excepciones nativas del modelo y no de Spring).
- **Puertos de Entrada (Inbound Ports):** Casos de uso definidos mediante interfaces para creación, listado y actualización de productos (`CrearProductoUseCase`, `ListarProductosUseCase`, `ActualizarStockUseCase`).
- **Puertos de Salida (Outbound Ports):** Contratos como `ProductoRepositoryPort` declarados **por el dominio, para el dominio**, definiendo cómo desea el dominio comunicarse con el mundo externo.
- **Servicio de Dominio (`ProductoDomainService`):** Orquesta los casos de uso implementando las interfaces de los *inbound ports* y utilizando los *outbound ports*. A diferencia de enfoques tradicionales, **carece de la anotación `@Service`** de Spring, manteniendo el núcleo descontaminado.

### 2. Capa de Adaptadores de Infraestructura (Adapters)
El "hexágono exterior" que implementa los puertos del dominio. Dependen del dominio, pero el dominio ignora su existencia.
- **Web Adapter (`adapter.in.web`):** El `ProductoController` que interactúa con HTTP REST inyectando los *inboud ports*. También un `GlobalExceptionHandler` convierte excepciones de dominio puras a códigos HTTP (400, 404).
- **Persistence Adapter (`adapter.out.persistence`):** Implementa el `ProductoRepositoryPort` mediante `ProductoRepositoryAdapter`. Solo aquí existe el conocimiento sobre Entity y Repository JPA (`ProductoJpaEntity`, `ProductoJpaRepository`). Transforma explícitamente entidades del dominio a entidades JPA y viceversa.

### 3. Configuración del Contenedor IO (Wiring)
- **Wiring Manual (`config.BeanConfiguration`):** Provisión manual del bean `ProductoDomainService` al contexto de Spring mediante `@Bean()`, asegurando que el framework se doblegue al diseño puro del dominio y no al revés.

## Tecnologías Utilizadas
- Java 17
- Spring Boot 3.2.x (Web, Data JPA)
- Base de datos en memoria H2
- Maven

## Evidencias de Ejecución
Dentro de la carpeta `/docs` de este proyecto se encuentran las evidencias del funcionamiento (una captura de pantalla y extractos de logs con `curl`), demostrando interacciones clave como:
1. Creación de Productos en el sistema (REST POST).
2. Verificación de stock y sus validaciones (REST PATCH), incluyendo el manejo de fallos para una reducción de inventario insuficiente (`StockInsuficienteException`).
