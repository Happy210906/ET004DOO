package com.techstore004d.et;
<<<<<<< HEAD
import com.techstore004d.et.view.ViewTech;
=======

import com.techstore004d.et.view.viewTech;
>>>>>>> 4a774b13198ab999d07437d2fc47769143cc5df7

import javafx.application.Application;
import javafx.stage.Stage;

public class TechStoreApp extends Application{
    @Override
    public void start(Stage stage) {
        viewTech vista = new viewTech();
        stage.setTitle("Servicios técnicos TECH");
        stage.setScene(vista.dispositivosScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
