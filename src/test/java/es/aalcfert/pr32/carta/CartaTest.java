package es.aalcfert.pr32.carta;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;

import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

public class CartaTest extends ApplicationTest {

    private Carta carta;

    @Override
    public void start(Stage ventana) {
        carta = new Carta();

        StackPane contenedor = new StackPane(carta);
        Scene escena = new Scene(contenedor, 300, 250);

        ventana.setScene(escena);
        ventana.show();
    }

    @Test
    public void empiezaBocaAbajo() {
        assertFalse(carta.isBocaArriba());
    }

    @Test
    public void empiezaSinSeleccionar() {
        assertFalse(carta.isSeleccionada());
    }

    @Test
    public void valorInicial() {
        assertEquals("A", carta.getValor());
    }

    @Test
    public void colorInicial() {
        assertEquals(Color.BLACK, carta.getColor());
    }

    @Test
    public void fondoReversoInicial() {
        assertEquals(Color.NAVY, carta.getFondoReverso());
    }

    @Test
    public void empiezaHabilitada() {
        assertFalse(carta.isDisabled());
    }

    @Test
    public void cambiarValor() {
        interact(() -> {
            carta.setValor("K");
            assertEquals("K", carta.getValor());
        });
    }

    @Test
    public void cambiarColor(){
        interact(() ->{
            carta.setColor(Color.RED);
            assertEquals(Color.RED, carta.getColor());
        });
    }

    @Test
    public void cambiarValorProperty() {
        interact(() -> {
            carta.valorProperty().set("Q");
            assertEquals("Q", carta.getValor());
        });
    }

    @Test
    public void bocaArribaProperty() {
        interact(()->{
            carta.bocaArribaProperty().setValue(true);
            assertTrue(carta.isBocaArriba());
        });
    }

    @Test
    public void actualizarTexto() {
        interact(() -> {
            carta.setBocaArriba(true);
            carta.setValor("K");

            Label texto = (Label) carta.lookup("#textoCarta");

            assertEquals("K", texto.getText());
        });
    }

    @Test
    public void seleccionarCarta() {
        clickOn(carta);
        assertTrue(carta.isSeleccionada());
    }

    @Test
    public void voltearCarta() {
        doubleClickOn(carta);
        assertTrue(carta.isBocaArriba());
    }

    @Test
    public void bordeSeleccionado() {
        clickOn(carta);

        assertEquals(Color.GOLD, carta.getBorder().getStrokes().get(0).getTopStroke());
    }

    @Test
    public void deshabilitarCarta() {
        interact(() -> {
            carta.setDisable(true);
        });

        clickOn(carta);

        assertFalse(carta.isSeleccionada());
        assertEquals(0.5, carta.getOpacity());
    }

    @Test
    public void eventoSeleccionar() {
        AtomicBoolean eventoEjecutado = new AtomicBoolean(false);

        interact(() -> {
            carta.setOnSeleccionar(evento -> {
                eventoEjecutado.set(true);
            });
        });

        clickOn(carta);

        assertTrue(eventoEjecutado.get());
    }

    @Test
    public void cambiarColores() {
        interact(() -> {
            carta.setFondoReverso(Color.GREEN);
            assertEquals(Color.GREEN, carta.getFondoReverso());

            carta.setColorBorde(Color.BLUE);
            assertEquals(Color.BLUE, carta.getColorBorde());
        });
    }

    @Test
    public void comprobarListener() {
        AtomicBoolean cambioDetectado = new AtomicBoolean(false);

        interact(() -> {
            carta.valorProperty().addListener((observable, anterior, nuevo) -> {
                cambioDetectado.set(true);
            });

            carta.setValor("J");
        });

        assertTrue(cambioDetectado.get());
    }
}