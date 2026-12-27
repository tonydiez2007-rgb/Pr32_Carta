package es.aalcfert.pr32.carta;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

public class HelloController {
    @FXML
    private HBox filaCartas;

    @FXML
    private HBox zonaDestino;

    @FXML
    private Carta carta;

    @FXML
    private void initialize(){

        carta.setOnSeleccionar(evento -> {
            System.out.println("Carta seleccionada: " + carta.getValor());
        });

        Image imagen = new Image(
                getClass().getResource("/imagenes/carta.png").toExternalForm()
        );

        carta.setImagen(imagen);

        Carta carta2 = new Carta();
        carta2.setValor("K");
        carta2.setColor(Color.BLACK);

        Carta carta3 = new Carta();
        carta3.setValor("7");
        carta3.setColor(Color.RED);

        filaCartas.getChildren().addAll(carta2, carta3);
        configurarArrastre(filaCartas, zonaDestino);
        configurarArrastre(zonaDestino, filaCartas);


    }

    private void configurarArrastre(HBox origen, HBox destino){
        //Mover
        destino.setOnDragOver(dragEvent -> {
            if (dragEvent.getGestureSource() instanceof Carta && dragEvent.getDragboard().hasString() && origen.getChildren().contains(dragEvent.getGestureSource())){
                dragEvent.acceptTransferModes(TransferMode.MOVE);
            }
            dragEvent.consume();
        });

        //Soltar
        destino.setOnDragDropped(dragEvent -> {
            boolean movida = false;
            if(dragEvent.getGestureSource() instanceof Carta && origen.getChildren().contains(dragEvent.getGestureSource())){
                Carta cartaMovida = (Carta) dragEvent.getGestureSource();
                origen.getChildren().remove(cartaMovida);
                destino.getChildren().add(cartaMovida);
                movida=true;
            }
            dragEvent.setDropCompleted(movida);
            dragEvent.consume();
        });
    }
}
