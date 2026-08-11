# Login

Sistema de autenticación de escritorio desarrollado en **Java Swing** con control de acceso basado en roles. Permite iniciar sesión como **administrador** o **usuario** y gestionar usuarios desde una interfaz gráfica.

## Características

- **Login con validación de credenciales** contra la base de datos.
- **Dos roles de acceso**:
  - `admin`: gestión completa de usuarios (crear, editar, eliminar y listar).
  - `user`: solo visualización de la lista de usuarios.
- **Alta de usuarios** con selección de rol.
- **Edición de usuarios** (usuario, contraseña y rol).
- **Eliminación de usuarios**.
- **Ventanas modales de confirmación y error**.
- Interfaz construida con Swing (generada con NetBeans Form Editor).

## Tecnologías

| Tecnología     | Versión   | Propósito                      |
|----------------|-----------|--------------------------------|
| Java           | 17        | Lenguaje de programación       |
| Maven          | -         | Gestión de dependencias        |
| Java Swing     | -         | Interfaz gráfica (GUI)         |
| JPA + EclipseLink | 2.7.10 | Persistencia / ORM             |
| MySQL          | 8.0.17    | Conector JDBC                  |

## Estructura del proyecto

```
Login/
└── src/main/java/com/mycompany/login/
    ├── Login.java                      # Clase principal (main)
    ├── logica/                         # Capa de lógica de negocio
    │   ├── Controladora.java           # Controladora de la lógica
    │   ├── Usuario.java                # Entidad Usuario
    │   └── Rol.java                    # Entidad Rol
    ├── persistencia/                   # Capa de persistencia (JPA)
    │   ├── ControladoraPersistencia.java
    │   ├── UsuarioJpaController.java
    │   ├── RolJpaController.java
    │   └── exceptions/                 # Excepciones personalizadas
    └── igu/                            # Interfaz gráfica de usuario
        ├── LoginInicial.java           # Ventana de login
        ├── PrincipalAdmin.java         # Panel del administrador
        ├── PrincipalUser.java          # Panel del usuario
        ├── AltaUsuarios.java           # Alta de usuarios
        └── EditarUsuarios.java         # Edición de usuarios
```

## Arquitectura

El proyecto sigue una arquitectura en capas:

- **Vista (`igu`)**: ventanas Swing que capturan los datos e interactúan con el usuario.
- **Lógica (`logica`)**: `Controladora` valida credenciales y orquesta las operaciones de negocio.
- **Persistencia (`persistencia`)**: `ControladoraPersistencia` y los controladores JPA encapsulan el acceso a MySQL mediante EclipseLink.

```
LoginInicial ──> Controladora ──> ControladoraPersistencia ──> JPA (EclipseLink) ──> MySQL
```

## Requisitos previos

- **JDK 17** o superior.
- **Maven 3.6** o superior.
- **MySQL** corriendo localmente en el puerto `3307`.

## Configuración de la base de datos

La conexión se define en `src/main/resources/META-INF/persistence.xml`:

| Propiedad | Valor por defecto |
|-----------|-------------------|
| URL       | `jdbc:mysql://localhost:3307/login?serverTimezone=UTC` |
| Usuario   | `root` |
| Contraseña | *(vacía)* |
| Driver    | `com.mysql.cj.jdbc.Driver` |

1. Crea la base de datos en MySQL:
   ```sql
   CREATE DATABASE login;
   ```
2. Ajusta `usuario` y `contraseña` en `persistence.xml` si tu instancia de MySQL los requiere.
3. Las tablas (`Usuario` y `Rol`) se generan automáticamente al iniciar la aplicación (`schema-generation` en modo `create`).

> **Nota:** el esquema se recrea en cada ejecución. Si no quieres perder los datos, cambia la propiedad `javax.persistence.schema-generation.database.action` de `create` a `none`.

Para poblar datos iniciales de prueba (roles y un usuario administrador), insértalos manualmente en la base de datos o crea usuarios desde la aplicación.

## Compilar y ejecutar

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn exec:java
```

Alternativamente, se puede ejecutar desde el JAR generado en `target/`:

```bash
java -jar target/Login-1.0-SNAPSHOT.jar
```

## Uso

1. **Login**: introduce nombre de usuario y contraseña.
2. Según el rol del usuario autenticado:
   - **admin**: pantalla con tabla de usuarios y botones para crear, editar, borrar y recargar.
   - **user**: pantalla de solo lectura con la lista de usuarios.
3. Botón **Limpiar** restablece los campos del formulario.
4. Botón **Salir** cierra la aplicación.

## Notas de seguridad

- Las contraseñas se almacenan en **texto plano** en la base de datos. Para entornos reales se recomienda cifrarlas (p. ej. con BCrypt).
- El ID del usuario se asigna manualmente (máximo existente + 1). Se recomienda usar `@GeneratedValue` con autoincremento.
