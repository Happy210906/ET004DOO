package com.techstore004d.et;

import com.techstore004d.et.view.ViewTech;

import javafx.application.Application;
import javafx.stage.Stage;

public class TechStoreApp extends Application{
    @Override
    public void start(Stage stage) {
        ViewTech vista = new ViewTech();
        stage.setTitle("Servicios técnicos TECH");
        stage.setScene(vista.dispositivosScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
