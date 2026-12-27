package es.aalcfert.pr32.carta;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class CartaController {
    @FXML
    private Label textoCarta;

    @FXML
    private ImageView imagenCarta;



    public void cambiarTexto(String texto){
        textoCarta.setText(texto);
    }

    public void cambiarColor(Color color){
        textoCarta.setTextFill(color);
    }

    public void cambiarImagen (Image imagen){
        imagenCarta.setImage(imagen);
    }
    public void mostrarImagen(boolean mostrar){
        imagenCarta.setVisible(mostrar);
        textoCarta.setVisible(!mostrar);
    }


}
