# TaskManager - Gestor básico de tareas

TaskManager es una aplicación de consola desarrollada en Java que permite administrar una lista de tareas pendientes. El proyecto aplica conceptos fundamentales de desarrollo profesional: separación de responsabilidades, excepciones personalizadas, logging con SLF4J y Log4j2, y pruebas unitarias con JUnit 5.

## Objetivo

El objetivo del proyecto es construir un sistema sencillo que permita:

- Crear tareas con un identificador, una descripción y un estado.
- Consultar todas las tareas registradas.
- Marcar una tarea como completada.
- Eliminar una tarea mediante su identificador.
- Controlar errores mediante excepciones verificadas y no verificadas.
- Registrar los eventos relevantes de la aplicación en archivos de log.
- Validar el comportamiento del servicio mediante pruebas unitarias.

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje y plataforma de ejecución |
| Maven | Gestión de dependencias y construcción del proyecto |
| SLF4J 2.0.9 | Fachada de logging |
| Log4j2 2.20.0 | Implementación y almacenamiento de logs |
| JUnit Jupiter 5.10.0 | Pruebas unitarias |

## Estructura del proyecto

```text
TaskManager/
├── logs/                              # Archivos de log generados
├── src/
│   ├── main/
│   │   ├── java/com/devsenior/
│   │   │   ├── Main.java             # Menú e interacción con el usuario
│   │   │   ├── exception/             # Excepciones personalizadas
│   │   │   ├── model/Tarea.java       # Modelo de una tarea
│   │   │   └── service/               # Reglas de negocio y validaciones
│   │   └── resources/log4j2.xml       # Configuración de Log4j2
│   └── test/java/
│       └── TareaServiceTest.java      # Pruebas unitarias del servicio
├── pom.xml                            # Configuración de Maven
└── README.md                          # Documentación del proyecto
```

## Arquitectura y responsabilidades

La aplicación utiliza una estructura por capas sencilla:

```text
Usuario
   │
   ▼
Main (interfaz de consola)
   │
   ▼
TareaService (reglas de negocio)
   ├── ValidacionService
   ├── List<Tarea> en memoria
   ├── Excepciones personalizadas
   └── SLF4J / Log4j2
```

### `Main`

Es el punto de entrada de la aplicación. Crea el servicio, presenta el menú, recibe los datos introducidos por el usuario y delega las operaciones a `TareaService`. También captura las excepciones del dominio y registra los errores.

### `Tarea`

Representa una tarea del sistema y contiene:

- `id`: identificador numérico generado automáticamente.
- `descripcion`: texto que explica la actividad pendiente.
- `completada`: indica si la tarea fue terminada.

El contador de identificadores es estático y comienza en 1. Toda tarea nueva comienza con el estado `completada = false`.

### `TareaService`

Concentra las reglas de negocio y mantiene las tareas en un `ArrayList`. Sus operaciones públicas son:

| Método | Responsabilidad |
|---|---|
| `agregarTarea(String)` | Valida la descripción y registra una nueva tarea |
| `listarTareas()` | Retorna las tareas registradas |
| `getTareaById(int)` | Busca una tarea mediante su ID |
| `tareaCompletada(int)` | Marca una tarea como completada |
| `eliminarTarea(int)` | Elimina una tarea existente |

### `ValidacionService`

Valida que la descripción recibida no sea `null` ni una cadena vacía. Si el dato es inválido, lanza `DatosInvalidosException`.

## Flujo de funcionamiento

Al iniciar el programa se muestra el siguiente menú:

```text
--- MENU DE TAREAS ---
1. Agregar Tareas
2. Listar Tareas
3. Completar Tareas
4. Eliminar Tareas
5. Salir
```

### Agregar una tarea

1. El usuario introduce una descripción.
2. `ValidacionService` comprueba el dato.
3. `Tarea` asigna automáticamente el ID y el estado inicial.
4. `TareaService` agrega el objeto a la lista.
5. La operación queda registrada en el log.

### Listar tareas

El servicio devuelve la lista y `Main` imprime cada tarea utilizando su método `toString()`. Si no hay elementos, se lanza `ListadeTareasVacias`.

Ejemplo de salida:

```text
Tarea{id=1, descripcion='Estudiar Java', completada=false}
Tarea{id=2, descripcion='Realizar pruebas', completada=true}
```

### Completar una tarea

El servicio busca el ID solicitado. Si existe y todavía está pendiente, cambia su estado a `true`. Si ya estaba completada, lanza `TareaCompletadaException`.

### Eliminar una tarea

El servicio comprueba primero que el ID exista y luego retira la tarea de la colección. Si no encuentra el ID, lanza `TareaNoEncontradaException`.

### Salir

La opción 5 finaliza el ciclo del menú, muestra el mensaje de salida y cierra el `Scanner`.

## Manejo de excepciones

El proyecto contiene excepciones verificadas y no verificadas:

| Excepción | Tipo | Situación |
|---|---|---|
| `DatosInvalidosException` | Verificada (`Exception`) | La descripción es nula o vacía |
| `TareaCompletadaException` | Verificada (`Exception`) | Se intenta completar nuevamente una tarea |
| `TareaNoEncontradaException` | No verificada (`RuntimeException`) | No existe una tarea con el ID solicitado |
| `ListadeTareasVacias` | No verificada (`RuntimeException`) | Se intenta listar sin tareas registradas |

Las excepciones del dominio se capturan en `Main` mediante bloques `try-catch`. De este modo, las reglas de negocio no dependen directamente de la interfaz de consola.

## Sistema de logging

SLF4J se utiliza como fachada y Log4j2 como implementación. La configuración se encuentra en `src/main/resources/log4j2.xml`.

Los eventos de la aplicación se almacenan en:

```text
logs/tarea.log
```

La configuración incluye:

- Formato con fecha, hilo, nivel, clase y mensaje.
- Rotación diaria.
- Rotación cuando el archivo alcanza 1 MB.
- Archivos históricos con fecha e índice.
- Nivel `DEBUG` habilitado para el paquete `com.devsenior`.

Actualmente el código registra eventos de nivel `INFO` durante las operaciones del servicio y eventos `ERROR` cuando `Main` captura una excepción.

Ejemplo:

```text
2026-06-22 14:21:54.090 [main] INFO  com.devsenior.service.TareaService - Cita registrada con exito: 1
2026-06-22 14:21:54.091 [main] INFO  com.devsenior.service.TareaService - Se elimino la tarea 1
```

## Pruebas unitarias

La clase `TareaServiceTest` utiliza JUnit 5 y crea un servicio nuevo antes de cada prueba mediante `@BeforeEach`.

La suite actual contiene nueve pruebas relacionadas con:

- Creación de tareas.
- Asignación de ID.
- Rechazo de descripciones nulas.
- Rechazo de descripciones vacías.
- Excepción al listar una colección vacía.
- Listado correcto cuando existen tareas.
- Contenido y tamaño de la lista retornada.
- Eliminación de una tarea existente.
- Confirmación de que una tarea eliminada ya no puede encontrarse.

Para ejecutar las pruebas:

```powershell
mvn test
```

Para limpiar resultados anteriores y ejecutar todo nuevamente:

```powershell
mvn clean test
```

Maven mostrará la cantidad de pruebas ejecutadas, errores y fallos. Si todas terminan correctamente, el resultado final será `BUILD SUCCESS`.

## Requisitos previos

Antes de ejecutar el proyecto se necesita:

- JDK 21.
- Maven 3.9 o superior.
- Acceso a Maven Central la primera vez que se descarguen las dependencias.

Comprobar las instalaciones:

```powershell
java -version
mvn -version
```

## Compilación

Desde la carpeta raíz del proyecto:

```powershell
mvn clean compile
```

Para compilar, ejecutar las pruebas y generar el archivo JAR:

```powershell
mvn clean package
```

El resultado se genera dentro de la carpeta `target/`.

## Ejecución

### Desde IntelliJ IDEA

1. Abrir como proyecto Maven la carpeta `TaskManager`.
2. Esperar a que Maven descargue las dependencias.
3. Abrir `src/main/java/com/devsenior/Main.java`.
4. Ejecutar el método `main`.
5. Interactuar con el menú desde la consola del IDE.

### Desde PowerShell

Primero se compila y se genera un archivo con el classpath de las dependencias:

```powershell
mvn compile dependency:build-classpath "-Dmdep.outputFile=classpath.txt"
$dependencies = Get-Content classpath.txt
java -cp "target/classes;$dependencies" com.devsenior.Main
```

## Persistencia de datos

La versión actual utiliza almacenamiento en memoria. Esto significa que:

- Las tareas están disponibles mientras el programa se encuentra en ejecución.
- Al cerrar la aplicación, la lista se pierde.
- No existe conexión con una base de datos ni escritura de tareas en archivos.

El enunciado del proyecto no exige persistencia permanente, por lo que este comportamiento corresponde al alcance actual.

## Evidencia de ejecución

La carpeta `logs/` contiene evidencia de operaciones ejecutadas por la aplicación y por las pruebas. Entre los eventos registrados se encuentran validaciones, creación, listado, búsqueda y eliminación de tareas.

La evidencia funcional también puede obtenerse mediante:

```powershell
mvn test
```

y ejecutando manualmente las opciones del menú desde `Main`.


## Autor y contexto académico

JUAN DIEGO PALACIOS OROZCO

Este proyecto fue desarrollado como proyecto integrador del módulo de Java, con énfasis en manejo de excepciones, logging profesional, depuración y pruebas unitarias.
