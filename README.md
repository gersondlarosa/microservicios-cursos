# Microservicio de Cursos (`microservicios-cursos`)

Este microservicio forma parte del ecosistema distribuido y se encarga de la gestión integral de los **Cursos** académicos de la plataforma. Su función principal consiste en administrar los periodos de estudio y establecer la asociación directa, mediante persistencia JPA, con los alumnos inscritos en cada uno de ellos.

## 🚀 Tecnologías y Requisitos

* **Java:** 17
* **Framework Principal:** Spring Boot 4.0.6
* **Ecosistema Cloud:** Spring Cloud 2025.1.1 (Netflix Eureka Client)
* **Persistencia:** Spring Data JPA / Hibernate
* **Base de Datos:** MySQL / MariaDB

---

## 🏗️ Arquitectura y Modelado de Datos

El microservicio destaca por una estructuración limpia basada en componentes genéricos reutilizables y mapeos relacionales:

1. **Relación Unidireccional (`@OneToMany`):**
   La entidad `Curso` contiene y gestiona una colección estructurada de estudiantes mediante una relación de uno a muchos basada en carga perezosa (`FetchType.LAZY`):
   * Un curso puede tener asignado un listado dinámico de objetos `Alumno`.
   * El modelo expone métodos utilitarios de conveniencia (`addAlumno` y `removeAlumno`) para manipular de forma segura los registros en memoria.

2. **Escaneo de Entidades Múltiples:**
   Dado que este módulo necesita mapear tanto su propia entidad local como la entidad de dominio externa, la clase principal declara explícitamente ambas rutas de paquetes:
   ```java
   @EntityScan({
       "com.formacionbdi.microservicios.commons.alumnos.models.entity", // Paquete Externo
       "com.formacionbdi.microservicios.app.cursos.models.entity"        // Paquete Local
   })
Arquitectura Genérica Reutilizable:Tanto la interfaz del servicio, su implementación y el controlador extienden de las superclases base del módulo centralizado (CommonController, CommonService, CommonServiceImpl), limitando el código repetitivo solo a las operaciones personalizadas (como el método de edición).⚙️ Configuración del Entorno (application.properties)Puerto Dinámico: Configurado en server.port=${PORT:0}, lo que faculta a Spring Boot para inicializar la aplicación utilizando cualquier puerto libre asignado aleatoriamente por el sistema operativo.ID Único de Instancia: Configura eureka.instance.instance-id combinando el nombre de la aplicación con un valor aleatorio (${random.value}). Esto es crucial para que Eureka diferencie correctamente las múltiples instancias de este servicio corriendo en paralelo.Base de Datos: Comparte el mismo esquema relacional centralizado db_microservicios_examenes apuntando a las credenciales locales preconfiguradas (root/sasa).🗺️ Endpoints del API REST (Personalizados)Adicionalmente a todas las operaciones CRUD heredadas por defecto (Listar todo, Buscar por ID, Crear y Eliminar), este módulo implementa un endpoint explícito para la actualización:MétodoEndpointDescripciónCuerpo de la Petición (JSON)PUT/{id}Actualiza la información base de un cursoArchivo JSON con los campos de modificación (nombre)Ejemplo de Petición para Editar (PUT)URL de Entrada: http://localhost:[PUERTO_DINÁMICO_ASIGNADO]/1Body (JSON):JSON{
  "nombre": "Matemáticas Avanzadas I"
}
🛠️ Compilación y Despliegue LocalRequisito Crítico PrevioEste microservicio depende estrictamente de las librerías compartidas de tu arquitectura. Asegúrate de ejecutar el comando de instalación en los directorios raíz correspondientes antes de compilar este módulo:Bash# Compilar primero e instalar en tu almacén local .m2
mvn clean install
Ejecutar el ServicioUna vez que el servidor de descubrimiento (Eureka Server) se encuentre levantado en el puerto 8761, puedes inicializar este microservicio ejecutando:Bashmvn spring-boot:run
