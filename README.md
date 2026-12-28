# Componente Carta

## Descripción

Carta es un componente personalizado de JavaFX diseñado
para reutilizarlo en diferentes juegos de cartas.

Permite mostrar texto o imágenes, cambiar sus colores,
voltear la carta, seleccionarla y arrastrarla.

Sus atributos son propiedades observables de JavaFX,
lo que permite modificar sus valores y actualizar
automáticamente su aspecto visual.

También se puede importar y configurar desde Scene Builder.

## Requisitos

- Java 25.
- JavaFX 25.
- Gradle.
- Scene Builder (opcional).

## Instalación mediante Gradle

1. Descargar el archivo [carta-component-1.0.0.jar](https://github.com/tonydiez2007-rgb/Pr32_Carta/releases/download/v1.0.0/carta-component-1.0.0.jar).   desde el apartado Releases de GitHub.
2. Crear una carpeta `libs` en la raíz del proyecto.
3. Copiar el JAR dentro de dicha carpeta.
4. Añadir la siguiente dependencia en `build.gradle.kts`:

```kotlin
dependencies {
    implementation(files("libs/carta-component-1.0.0.jar"))
}
```

5. Si el proyecto utiliza módulos, añadir en `module-info.java`:

```java
requires es.aalcfert.pr32.carta;
```

6. Recargar Gradle e importar la clase Carta:

```java
import es.aalcfert.pr32.carta.Carta;
```

## Importación en Scene Builder

1. Abrir Scene Builder.
2. Pulsar el engranaje del panel Library.
3. Seleccionar JAR/FXML Manager.
4. Pulsar Add Library/FXML from file.
5. Seleccionar el archivo `carta-component-1.0.0.jar`.
6. Marcar Carta y pulsar Import Component.
7. Buscar el componente en la sección Custom.
8. Arrastrarlo a la interfaz y modificar sus propiedades
   desde el Inspector.

## Propiedades configurables

| Propiedad | Tipo | Valor por defecto | Descripción |
|---|---|---|---|
| valor | String | A | Texto de la carta. |
| bocaArriba | boolean | false | Indica si la carta está boca arriba. |
| color | Color | BLACK | Color del texto. |
| fondoReverso | Color | NAVY | Color de la parte trasera. |
| seleccionada | boolean | false | Indica si está seleccionada. |
| colorBorde | Color | BLACK | Color del borde sin seleccionar. |
| imagen | Image | null | Imagen que sustituye al texto. |
| disable | boolean | false | Deshabilita la interacción. |

## Eventos e interacciones

- Un clic selecciona o deselecciona la carta.
- Un doble clic voltea la carta.
- Al seleccionar la carta, su borde cambia a dorado.
- Al deshabilitarla, su opacidad disminuye al 50 %.
- Permite iniciar el arrastre mediante Drag and Drop.

### Evento personalizado

El evento `onSeleccionar` permite ejecutar una acción
cuando la carta pasa a estar seleccionada.

## Ejemplo de utilización en Java

Dentro del método `start()` de una aplicación JavaFX:

```java
Carta carta = new Carta();

carta.setValor("K");
carta.setColor(Color.RED);
carta.setBocaArriba(true);

carta.setOnSeleccionar(evento -> {
    System.out.println("Carta seleccionada: " + carta.getValor());
});

StackPane contenedor = new StackPane(carta);
Scene escena = new Scene(contenedor, 300, 250);
ventana.setScene(escena);
ventana.show();
```

## Ejemplo de utilización en FXML

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import es.aalcfert.pr32.carta.Carta?>
<?import javafx.scene.layout.HBox?>

<HBox xmlns:fx="http://javafx.com/fxml" spacing="15">
    <children>
        <Carta valor="K" bocaArriba="true" color="RED"/>
        <Carta valor="A" bocaArriba="false"/>
    </children>
</HBox>
```

## Contribuciones

Para contribuir al proyecto:

1. Realizar un fork del repositorio.
2. Clonar el repositorio.
3. Crear una rama para realizar las modificaciones.
4. Comprobar que los tests funcionan correctamente.
5. Crear una Pull Request explicando los cambios.

## Capturas del componente

### Boca arriba
![Carta boca arriba](capturas/boca-arriba.png)

### Boca abajo
![Carta boca abajo](capturas/boca-abajo.png)

### Carta seleccionada
![Carta seleccionada](capturas/seleccionada.png)

### Carta deshabilitada
![Carta deshabilitada](capturas/deshabilitada.png)

## Compilación desde el código fuente

Para compilar el proyecto, es necesario tener Java 25
y JavaFX 25 instalados.

Hay que adaptar la ruta del SDK de JavaFX en
`build.gradle.kts` a la ubicación de cada ordenador.

Para generar el JAR, ejecutar `gradlew.bat jar`.
Para ejecutar las pruebas, utilizar `gradlew.bat test`.