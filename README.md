# Ejercicio 20 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 20 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una aplicación con una ventana principal que muestre un diálogo de alerta al pulsar un botón.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana principal con un botón llamado **Mostrar alerta**.

Cuando el usuario pulsa el botón, aparece un cuadro de diálogo de tipo información con el siguiente mensaje:

```text
Has pulsado el botón y se ha mostrado esta alerta.
```

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Label`: control utilizado para mostrar texto.
- `Button`: botón que ejecuta una acción.
- `Alert`: clase utilizada para crear diálogos de alerta.
- `Alert.AlertType.INFORMATION`: tipo de alerta informativa.
- `setOnAction`: método utilizado para ejecutar código al pulsar un botón.
- `showAndWait`: muestra la alerta y espera a que el usuario la cierre.
- `VBox`: layout que organiza los elementos en vertical.

## Estructura del proyecto

```text
Ejercicio20_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
