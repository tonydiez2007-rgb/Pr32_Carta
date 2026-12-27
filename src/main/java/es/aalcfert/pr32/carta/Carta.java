package es.aalcfert.pr32.carta;

import javafx.beans.property.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class Carta extends StackPane {
    private CartaController controlador = new CartaController();

    private StringProperty valor=new SimpleStringProperty(this,"valor","A");

    private BooleanProperty bocaArriba=new SimpleBooleanProperty(this,"bocaArriba",false);

    private ObjectProperty<Color> color = new SimpleObjectProperty<>(this, "color", Color.BLACK);

    private ObjectProperty<Color>  fondoReverso=new SimpleObjectProperty<>(this, "fondoReverso", Color.NAVY);

    private BooleanProperty seleccionada = new SimpleBooleanProperty(this, "seleccionada", false);

    private ObjectProperty<Color> colorBorde= new SimpleObjectProperty<>(this, "colorBorde", Color.BLACK);

    private ObjectProperty<Image> imagen = new SimpleObjectProperty<>(this, "imagen", null);

    private EventHandler<ActionEvent> onSeleccionar;

    public EventHandler<ActionEvent> getOnSeleccionar() {
        return onSeleccionar;
    }

    public void setOnSeleccionar(EventHandler<ActionEvent> onSeleccionar) {
        this.onSeleccionar = onSeleccionar;
    }

    public Image getImagen() {
        return imagen.get();
    }

    public ObjectProperty<Image> imagenProperty() {
        return imagen;
    }

    public void setImagen(Image imagen) {
        this.imagen.set(imagen);
    }

    public boolean isSeleccionada() {
        return seleccionada.get();
    }

    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada.set(seleccionada);
    }

    public BooleanProperty seleccionadaProperty() {
        return seleccionada;
    }

    public Color getColorBorde() {
        return colorBorde.get();
    }

    public ObjectProperty<Color> colorBordeProperty() {
        return colorBorde;
    }

    public void setColorBorde(Color colorBorde) {
        this.colorBorde.set(colorBorde);
    }

    public Color getFondoReverso() {

        return fondoReverso.get();
    }

    public void setFondoReverso(Color fondoReverso) {
        this.fondoReverso.set(fondoReverso);

    }

    public ObjectProperty<Color> fondoReversoProperty() {
        return fondoReverso;
    }

    public Color getColor() {
        return color.get();
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public ObjectProperty<Color> colorProperty() {
        return color;
    }

    public String getValor() {
        return valor.get();
    }

    public void setValor(String valor) {
        this.valor.set(valor);
    }

    public StringProperty valorProperty() {
        return valor;
    }

    public boolean isBocaArriba() {
        return bocaArriba.get();
    }

    public void setBocaArriba(boolean bocaArriba) {
        this.bocaArriba.set(bocaArriba);
    }

    public BooleanProperty bocaArribaProperty() {
        return bocaArriba;
    }


    public Carta(){
        try {
            FXMLLoader loader = new FXMLLoader();

            loader.setRoot(this);
            loader.setController(controlador);
            loader.setLocation(getClass().getResource("Carta.fxml"));
            loader.load();

            valor.addListener((observable, anterior, nuevo) -> {
                actualizarVista();
            });

            bocaArriba.addListener((observable, anterior, nuevo) -> {
                actualizarVista();
            });

            seleccionada.addListener((observable, anterior, nuevo) -> {
                actualizarVista();

                // Si acaba de seleccionarse, aviso a la aplicación
                if (nuevo && onSeleccionar != null) {
                    onSeleccionar.handle(new ActionEvent(this, this));
                }
            });

            color.addListener((observable, anterior, nuevo) -> {
                actualizarVista();
            });

            fondoReverso.addListener((observable, anterior, nuevo) -> {
                actualizarVista();
            });

            colorBorde.addListener((observable, anterior, nuevo) ->{
                actualizarVista();
            });

            imagen.addListener((observableValue, anterior, nuevo) ->{
                actualizarVista();
            } );

            // Muestro la carta con sus valores iniciales
            actualizarVista();

            setOnMouseClicked(evento -> {
                if(evento.getClickCount()==2){
                voltear();
                }
                else if (evento.getClickCount()==1){
                 setSeleccionada(!isSeleccionada());
                }
            });

            disabledProperty().addListener((observable, valorAnterior, valorNuevo) -> {
                if (valorNuevo) {
                    setOpacity(0.5);
                } else {
                    setOpacity(1);
                }
            });

            setOnDragDetected(evento ->{
                Dragboard tablero = startDragAndDrop(TransferMode.MOVE);
                ClipboardContent contenido = new ClipboardContent();
                contenido.putString(getValor());
                tablero.setContent(contenido);
                evento.consume();
            });

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void cambiarTexto (String texto){
        controlador.cambiarTexto(texto);
    }

    private void actualizarVista(){
        if (isBocaArriba()){
            controlador.cambiarTexto(getValor());
            cambiarFondo(Color.WHITE);
            controlador.cambiarColor(getColor());

            controlador.cambiarImagen(getImagen());
            controlador.mostrarImagen(getImagen()!=null);
        }
        else {
            controlador.cambiarTexto("?");
            cambiarFondo(getFondoReverso());
            controlador.cambiarColor(Color.WHITE);

            controlador.mostrarImagen(false);

        }
        actualizarBorde();
    }

    public void voltear() {
        setBocaArriba(!isBocaArriba());
    }

    private void cambiarFondo(Color fondo){
        BackgroundFill relleno = new BackgroundFill(fondo, new CornerRadii(10), Insets.EMPTY);
        Background nuevoFondo = new Background(relleno);

        this.setBackground(nuevoFondo);
    }

    private void actualizarBorde(){
        Color colorAplicado;
        double grosor;
        if (isSeleccionada()){
            colorAplicado=Color.GOLD;
            grosor=3;
        }
        else {
            colorAplicado=getColorBorde();
            grosor=1;
        }
        BorderStroke trazo = new BorderStroke(colorAplicado, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(grosor));
        Border nuevoBorde = new Border(trazo);
        this.setBorder(nuevoBorde);
    }
}
