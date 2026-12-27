module es.aalcfert.pr32.carta {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.aalcfert.pr32.carta to javafx.fxml;
    exports es.aalcfert.pr32.carta;
}