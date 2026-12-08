# ResuelveYa

Sistema web para el registro y seguimiento de incidentes y solicitudes de soporte, desarrollado con OpenXava.

## Tecnologías

- Java 17 o superior
- OpenXava 8.0.2
- Jakarta EE
- Spring Boot
- JPA/Hibernate
- HSQLDB para desarrollo local
- Maven

## Requisitos previos

- Java 17 o superior
- Maven instalado, o Maven disponible mediante WSL
- Git

## Compilar con WSL

Desde WSL:

```bash
cd /mnt/d/projects/proyecto
mvn clean package
```

La compilación correcta termina con:

```text
BUILD SUCCESS
```

## Ejecutar en modo desarrollo

```bash
cd /mnt/d/projects/proyecto
mvn spring-boot:run
```

También puede ejecutarse desde PowerShell si Maven está disponible en Windows:

```powershell
cd D:\projects\proyecto
mvn spring-boot:run
```

## Ejecutar el archivo empaquetado

Después de ejecutar `mvn clean package`:

```bash
java -jar target/proyecto.war
```

En Windows:

```powershell
java -jar D:\projects\proyecto\target\proyecto.war
```

La aplicación queda disponible en:

<http://localhost:8080/proyecto>

También puede usarse:

<http://127.0.0.1:8080/proyecto>

La aplicación inicia automáticamente una instancia local de HSQLDB mediante `DBServer.start("proyecto-db")`.

## Acceso local

La instalación de desarrollo de OpenXava incluye las credenciales iniciales:

```text
Usuario: admin
Contraseña: admin
```

Estas credenciales son únicamente para desarrollo local y deben cambiarse en un entorno real.

## Módulos principales

OpenXava genera automáticamente las pantallas para:

- Categoría
- Persona
- Ticket

El módulo Ticket incluye referencias a solicitante, responsable y categoría, además de la colección maestro-detalle de comentarios.

## Estructura relevante

```text
src/main/java/com/resuelveya/proyecto/
├── ProyectoApplication.java
├── modelo/
│   ├── Persona.java
│   ├── Categoria.java
│   ├── Ticket.java
│   ├── Comentario.java
│   ├── ValidadorTransiciones.java
│   ├── Rol.java
│   ├── Estado.java
│   └── Prioridad.java
└── herramientas/
    └── DBManager.java
```

## Detener la aplicación

En la terminal donde se está ejecutando, presiona:

```text
Ctrl+C
```

## Subir a GitHub

Después de crear el repositorio remoto:

```bash
git add .
git commit -m "Implementa modelo inicial de ResuelveYa en OpenXava"
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

No subas la carpeta `target/` ni la base de datos local `data/`; ambas están excluidas mediante `.gitignore`.
