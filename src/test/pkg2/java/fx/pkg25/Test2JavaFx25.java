/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test.pkg2.java.fx.pkg25;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author bri4n
 */
public class Test2JavaFx25 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
        Label titulo = new Label("Hola mundo");
        
        Button b1 = new Button("Boton 1");
        Button b2 = new Button("Boton 2");
        Button b3 = new Button("Boton 3");
        
        //vertical
        VBox layout = new VBox(10, titulo, b1, b2, b3);
        
        //horizontal
        //HBox layout = new HBox(10, titulo, b1, b2, b3);
        
        layout.setAlignment(Pos.CENTER);
        
        Scene scene = new Scene(layout, 300, 200);

        stage.setScene(scene);
        
        stage.setTitle("Mi primer programa JavaFX");
        
        stage.show();
        
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Application.launch(args);
    }
    
}
