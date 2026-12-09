module eus.liburutegia {
    requires javafx.controls;
    requires javafx.fxml;

    exports eus.liburutegia;

    opens eus.liburutegia.controller to javafx.fxml;
}
