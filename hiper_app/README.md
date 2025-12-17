# API de Gestión de Estudiantes y Calificaciones

API RESTful desarrollada en Java con Spring Boot para gestionar estudiantes y sus calificaciones.

## 🚀 Características

- ✅ Gestión de **Estudiantes** con información personal
- ✅ Gestión de **Materias/Asignaturas** 
- ✅ Gestión de **Calificaciones** (solo editable, no se permite modificar información del estudiante)
- ✅ Gestión de **Cursos** (opcional)
- ✅ Cada estudiante tiene al menos 5 materias registradas
- ✅ Cálculo de **promedio individual** por estudiante
- ✅ Cálculo de **promedio general** de todos los estudiantes
- ✅ Cálculo de **promedio por curso**
- ✅ Base de datos H2 (persistente en archivo)
- ✅ Documentación con **Swagger/OpenAPI**

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (Base de datos local)
- **Lombok** (Reducción de código boilerplate)
- **SpringDoc OpenAPI** (Swagger UI)
- **Maven** (Gestión de dependencias)

## 📋 Requisitos Previos

- Java 17 o superior
- Maven 3.6+

## 🚀 Cómo Ejecutar

### 1. Clonar el repositorio
```bash
git clone <url-del-repositorio>
cd hiper
```

### 2. Compilar el proyecto
```bash
./mvnw clean install
```

### 3. Ejecutar la aplicación
```bash
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📖 Documentación de la API

### Swagger UI
Accede a la documentación interactiva de la API:
- **URL:** http://localhost:8080/swagger-ui.html

### OpenAPI JSON
- **URL:** http://localhost:8080/api-docs

### Consola H2 (Base de Datos)
- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:file:./data/hiperdb`
- **Usuario:** `sa`
- **Contraseña:** (vacío)

## 🔗 Endpoints Principales

### Estudiantes (`/api/students`)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/students` | Obtener todos los estudiantes con calificaciones y promedios |
| GET | `/api/students/{id}` | Obtener estudiante por ID |
| POST | `/api/students` | Crear nuevo estudiante |
| DELETE | `/api/students/{id}` | Eliminar estudiante |
| GET | `/api/students/course/{courseId}` | Obtener estudiantes por curso |
| GET | `/api/students/search?name={name}` | Buscar estudiantes por nombre |

### Calificaciones (`/api/grades`)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/grades` | Obtener todas las calificaciones |
| GET | `/api/grades/{id}` | Obtener calificación por ID |
| POST | `/api/grades` | Crear nueva calificación |
| PUT | `/api/grades/{id}` | **Actualizar calificación** (solo score, comments, evaluationType) |
| DELETE | `/api/grades/{id}` | Eliminar calificación |
| GET | `/api/grades/student/{studentId}` | Calificaciones por estudiante |
| GET | `/api/grades/student/{studentId}/average` | **Promedio del estudiante** |
| GET | `/api/grades/general-average` | **Promedio general de todos** |
| GET | `/api/grades/course/{courseId}/average` | Promedio por curso |

### Materias (`/api/subjects`)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/subjects` | Obtener todas las materias |
| GET | `/api/subjects/{id}` | Obtener materia por ID |
| POST | `/api/subjects` | Crear nueva materia |
| PUT | `/api/subjects/{id}` | Actualizar materia |
| DELETE | `/api/subjects/{id}` | Eliminar materia |

### Cursos (`/api/courses`) - Opcional
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/courses` | Obtener todos los cursos |
| GET | `/api/courses/{id}` | Obtener curso por ID |
| POST | `/api/courses` | Crear nuevo curso |
| PUT | `/api/courses/{id}` | Actualizar curso |
| DELETE | `/api/courses/{id}` | Eliminar curso |

### Estadísticas (`/api/statistics`)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/statistics` | Obtener estadísticas generales del sistema |

## 📝 Ejemplos de Uso

### Crear un estudiante
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez",
    "email": "juan.perez@email.com",
    "studentCode": "EST001",
    "courseId": 1
  }'
```

### Agregar una calificación
```bash
curl -X POST http://localhost:8080/api/grades \
  -H "Content-Type: application/json" \
  -d '{
    "score": 8.5,
    "comments": "Buen desempeño en el examen",
    "evaluationType": "EXAMEN",
    "studentId": 1,
    "subjectId": 1
  }'
```

### Actualizar una calificación
```bash
curl -X PUT http://localhost:8080/api/grades/1 \
  -H "Content-Type: application/json" \
  -d '{
    "score": 9.0,
    "comments": "Calificación actualizada",
    "evaluationType": "EXAMEN"
  }'
```

### Obtener promedio de un estudiante
```bash
curl http://localhost:8080/api/grades/student/1/average
```

### Obtener promedio general
```bash
curl http://localhost:8080/api/grades/general-average
```

## 📊 Datos de Prueba

Al iniciar la aplicación por primera vez, se cargan automáticamente datos de prueba:

- **2 Cursos:** Ingeniería en Sistemas e Ingeniería Industrial
- **11 Materias** distribuidas entre ambos cursos
- **8 Estudiantes** con códigos únicos
- **Calificaciones** para cada estudiante en todas sus materias (mínimo 5)

## 🏗️ Estructura del Proyecto

```
src/main/java/com/hiper/hiper/
├── HiperApplication.java          # Clase principal
├── config/
│   ├── OpenApiConfig.java         # Configuración Swagger
│   └── DataInitializer.java       # Datos de prueba
├── controller/
│   ├── CourseController.java
│   ├── StudentController.java
│   ├── SubjectController.java
│   ├── GradeController.java
│   └── StatisticsController.java
├── dto/
│   ├── CourseDTO.java
│   ├── CourseCreateDTO.java
│   ├── StudentDTO.java
│   ├── StudentCreateDTO.java
│   ├── SubjectDTO.java
│   ├── SubjectCreateDTO.java
│   ├── GradeDTO.java
│   ├── GradeCreateDTO.java
│   ├── GradeUpdateDTO.java
│   └── StatisticsDTO.java
├── entity/
│   ├── Course.java
│   ├── Student.java
│   ├── Subject.java
│   └── Grade.java
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
├── repository/
│   ├── CourseRepository.java
│   ├── StudentRepository.java
│   ├── SubjectRepository.java
│   └── GradeRepository.java
└── service/
    ├── CourseService.java
    ├── StudentService.java
    ├── SubjectService.java
    ├── GradeService.java
    └── StatisticsService.java
```

## 📌 Notas Importantes

1. **Las calificaciones son editables**, pero **la información del estudiante no se puede modificar** a través del endpoint de calificaciones.

2. **Cada estudiante debe tener al menos 5 materias** con calificaciones registradas.

3. **Los promedios se calculan automáticamente** y se muestran en las respuestas de la API.

4. **La base de datos H2 es persistente** (se guarda en el directorio `./data/`).

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.
