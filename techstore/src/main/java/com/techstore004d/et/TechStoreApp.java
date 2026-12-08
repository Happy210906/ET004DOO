package com.techstore004d.et;

import com.techstore004d.et.view.viewTech;
import javafx.application.Application;
import javafx.stage.Stage;

public class TechStoreApp extends Application{
    
    @Override
    public void start(Stage stage) {
        viewTech vista = new viewTech();
        stage.setTitle("Servicio técnico TECH");
        stage.setScene(vista.dispositivosScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
