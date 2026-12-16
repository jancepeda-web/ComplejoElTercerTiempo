module cl.duoc.complejoeltertiempo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.complejoeltercertiempo to javafx.fxml;
    opens cl.duoc.complejoeltercertiempo.controlador to javafx.fxml;
    opens cl.duoc.complejoeltercertiempo.modelo to javafx.base;

    exports cl.duoc.complejoeltercertiempo;
}