# 🎬 Gestor CRUD del catálogo de películas

> Aplicación de consola para gestionar un catálogo de películas, realizada para el curso de *Acceso a Datos*. Lee y escribe los registros directamente en un archivo XML usando **JDOM2**. El archivo de datos incluye 45 películas de ejemplo.

## ✨ Funcionalidades

- Mostrar todas las películas del catálogo.
- Buscar una película por ID.
- Añadir una película (se asigna automáticamente un ID nuevo: el máximo actual + 1).
- Modificar una película existente por ID.
- Eliminar una película por ID, con confirmación explícita `S/N` en la consola.
- Los cambios se guardan en `peliculas.xml` con formato XML legible (*pretty print*).

## 🎮 Menú

```text
===== CATALOGO DE PELICULAS =====
1. Mostrar todas las peliculas
2. Buscar una pelicula por ID
3. Anadir una pelicula
4. Modificar una pelicula por ID
5. Eliminar una pelicula por ID
0. Salir
==================================
```

Selecciona una opción escribiendo su número y pulsando Enter. Los mensajes de la aplicación están en español.

## 📁 Estructura del proyecto

```text
.
├── pom.xml                             # Configuración Maven: Java 25, JDOM2 2.0.6.1
├── src/main/java/com/example/
│   ├── Main.java                       # Punto de entrada; abre peliculas.xml
│   ├── Menu.java                       # Menú de consola y entrada de datos
│   ├── CatalogoPeliculas.java          # Operaciones CRUD sobre el documento XML
│   └── Pelicula.java                   # Modelo de película (id, título, director, año, género)
├── src/main/resources/
│   └── peliculas.xml                   # Archivo de datos (45 películas)
└── target/                             # Salida de compilación (generado, ignorado por Git)
```

El XML que guarda la aplicación tiene este aspecto:

```xml
<peliculas>
  <pelicula>
    <id>1</id>
    <titulo>Interstellar</titulo>
    <director>Christopher Nolan</director>
    <anio>2014</anio>
    <genero>Ciencia ficción</genero>
  </pelicula>
  ...
</peliculas>
```

## ▶️ Cómo ejecutarlo

Requisitos: **JDK 25** y **Maven**.

Desde la raíz del proyecto (la ruta relativa al XML se resuelve desde ahí):

```bash
mvn compile
mvn exec:java -Dexec.mainClass=com.example.Main
```

También puedes abrir el proyecto en tu IDE y ejecutar `com.example.Main` directamente.

Actualmente no hay fuentes de prueba en `src/test/java`.

## 📝 Notas

- `Main` usa la ruta relativa `src/main/resources/peliculas.xml`, así que hay que lanzar el programa desde la raíz del proyecto.
- Cada opción del menú termina con una pulsación extra de Enter para pausar antes de volver a mostrar el menú.
- La entrada numérica se procesa con `Integer.parseInt`; escribir texto no numérico provocará una excepción.
- `target/` lo genera Maven y está excluido mediante `.gitignore`.
