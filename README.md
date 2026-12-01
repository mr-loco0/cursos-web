# Cursos Web – Aplicación web del centro de capacitación

Aplicación web hecha con **Spring Boot, Thymeleaf y Bootstrap** que consume el servicio web
`cursos-api` (proyecto aparte, puerto 8080). Esta aplicación **no guarda datos**: todo lo que muestra
lo pide al servicio web mediante llamadas HTTP.

## 1. Requerimientos del software

### Funcionales
| Código | Requerimiento |
|---|---|
| RF-01 | Ver la lista de cursos con inscritos y lugares disponibles de cada uno. |
| RF-02 | Crear, editar y eliminar cursos. |
| RF-03 | Registrar, editar y eliminar participantes. |
| RF-04 | Inscribir a un participante en un curso. |
| RF-05 | Mostrar un mensaje claro si la inscripción se rechaza (duplicada o curso lleno). |
| RF-06 | Consultar las inscripciones, con filtro por curso, y cancelarlas. |

### No funcionales
- **Usabilidad**: cada tarea frecuente se hace en pocos clics; mensajes en lenguaje sencillo.
- **Accesibilidad**: tipografía legible, contraste adecuado, etiquetas en los campos y diseño adaptable a celular.
- **Mantenibilidad**: capas separadas (MVC + DAO) y código documentado.
- **Robustez**: si el servicio web no responde, se muestra una pantalla que explica qué hacer.

## 2. Metodología
Desarrollo **iterativo e incremental**: análisis, servicio web (`cursos-api`), cliente web con una pantalla
por entidad, pruebas y documentación. Cada etapa deja algo funcionando que se puede probar.

## 3. Tecnología
Java 17 · Spring Boot 4 · Spring MVC · Thymeleaf · Bootstrap 5.3 (por CDN) · RestClient (cliente HTTP) · Bean Validation · JUnit y Mockito · Maven.

## 4. Arquitectura: MVC y DAO
```
Navegador -> Controller -> DAO (RestClient) -> Servicio web cursos-api
                |
                +-> Modelo -> Vista (plantilla Thymeleaf + Bootstrap) -> Navegador
```
- **Modelo** (`model/`): `Curso`, `Participante`, `Inscripcion` (datos que devuelve el servicio) y `model/form/` (lo que escribe el usuario, con validaciones).
- **Vista** (`resources/templates/`): páginas HTML con Thymeleaf y Bootstrap; `fragments/base.html` reutiliza encabezado, menú y avisos.
- **Controlador** (`controller/`): recibe la petición, valida el formulario, llama al DAO y elige la vista.
- **DAO** (`dao/`): una interfaz por entidad (`CursoDao`...) y su implementación `...DaoRest`, que hace las llamadas HTTP. Si algún día los datos vinieran de otro lugar, solo se cambia la implementación.

## 5. Pantallas
| Ruta | Pantalla |
|---|---|
| `/cursos` | Lista de cursos con medidor de lugares (verde: hay lugar, ámbar: quedan pocos, rojo: completo) |
| `/cursos/nuevo`, `/cursos/{id}/editar` | Formulario de curso |
| `/participantes` y formularios | Gestión de participantes |
| `/inscripciones` | Lista de inscripciones con filtro por curso |
| `/inscripciones/nueva` | Formulario para inscribir (los cursos llenos aparecen deshabilitados) |

## 6. Buenas prácticas de interfaz aplicadas
- Medidor de lugares con color y texto (no depende solo del color).
- Botones con verbos claros ("Crear curso", "Inscribir", "Cancelar inscripción").
- Confirmación antes de eliminar o cancelar.
- Errores de validación junto a cada campo y errores del servicio en un aviso visible.
- Estados vacíos que invitan a la siguiente acción.
- Menú que indica la sección actual y se adapta a pantallas pequeñas.

## 7. Cómo ejecutarla
1. Enciende primero **cursos-api** (puerto 8080).
2. Abre este proyecto en IntelliJ y ejecuta `CursosWebApplication`, o usa `.\mvnw.cmd spring-boot:run`.
3. Entra a `http://localhost:8081`.
4. Si el servicio web está en otra dirección, cambia `api.base-url` en `application.properties`.
5. Bootstrap y la tipografía se cargan por internet (CDN): hace falta conexión para ver los estilos completos.

## 8. Pruebas de funcionamiento
**Automáticas** (sin necesidad de encender el servicio web): `.\mvnw.cmd test`

**Manuales** (con ambos proyectos encendidos):
| # | Caso | Resultado esperado |
|---|---|---|
| 1 | Abrir `/cursos` | Se listan los cursos con sus lugares disponibles |
| 2 | Crear un curso con el nombre vacío | Aparece el error junto al campo y no se guarda |
| 3 | Crear un curso con datos válidos | Vuelve a la lista con el aviso de éxito |
| 4 | Inscribir a un participante en un curso con lugar | Aparece en Inscripciones y baja un lugar disponible |
| 5 | Repetir la misma inscripción | Aviso rojo: ya está inscrito en el curso |
| 6 | Inscribir en un curso lleno (el curso de cupo 3 con 3 personas) | La opción aparece deshabilitada; si se fuerza, el servicio la rechaza |
| 7 | Cancelar una inscripción | Se libera el lugar y la lista se actualiza |
| 8 | Eliminar un curso con inscritos | Aviso rojo: no se puede eliminar |
| 9 | Apagar `cursos-api` y abrir `/cursos` | Pantalla "No pudimos cargar la información" |
