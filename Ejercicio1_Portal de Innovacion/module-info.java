module Project.Final.Grupal {
    requires javafx.controls;
    requires javafx.graphics;
    requires java.base;
    exports Model;
    exports View;
    opens Model to javafx.base;
}