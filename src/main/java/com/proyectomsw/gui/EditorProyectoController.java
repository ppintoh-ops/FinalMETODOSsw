package com.proyectomsw.gui;

import com.proyectomsw.core.Proyecto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.input.MouseEvent;
import javafx.scene.Group;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EditorProyectoController {

    @FXML
    private Label tituloProyecto;
    @FXML
    private Pane lienzo;
    private double offsetArrastreX;
    private double offsetArrastreY;
    private int contadorEstados = 1;
    private Proyecto proyectoActual;


    public void setProyecto(Proyecto proyecto) {
        this.proyectoActual = proyecto;
        tituloProyecto.setText("Lienzo de Modelado: " + proyecto.getNombre());
    }

    // Acción para el botón de regresar
    @FXML
    public void volverAlMenu(ActionEvent event) {
        try {
            // Volvemos a cargar la ventana principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/VentanaPrincipal.fxml"));
            Parent raiz = loader.load();

            // Obtenemos la ventana actual y cambiamos la escena
            Stage escenario = (Stage) ((Node) event.getSource()).getScene().getWindow();
            escenario.setScene(new Scene(raiz, 800, 600));
        } catch (IOException e) {
            System.out.println("❌ Error al volver al menú: " + e.getMessage());
        }
    }


    @FXML
    public void clicEnLienzo(MouseEvent event) {
        if (event.isConsumed()) {
            return;
        }

        double posicionX = event.getX();
        double posicionY = event.getY();

        // 1. Creamos el contenedor "Grupo" que unirá al círculo y al texto
        Group nodoEstado = new Group();

        // 2. Creamos el círculo centrado en el origen (0,0) del grupo
        Circle circulo = new Circle(0, 0, 20);
        circulo.setFill(Color.web("#3498db"));
        circulo.setStroke(Color.web("#2980b9"));
        circulo.setStrokeWidth(2);

        // 3. Creamos el texto con el identificador del estado (Ej: E1, E2...)
        Text texto = new Text("E" + contadorEstados++);
        texto.setFont(Font.font("System", FontWeight.BOLD, 12));
        texto.setFill(Color.WHITE);

        // Pequeño ajuste para centrar visualmente el texto dentro del círculo
        texto.setX(-7);
        texto.setY(4);

        // 4. Metemos el círculo y el texto dentro del grupo
        nodoEstado.getChildren().addAll(circulo, texto);

        // 5. Posicionamos el grupo completo en las coordenadas del clic
        nodoEstado.setLayoutX(posicionX);
        nodoEstado.setLayoutY(posicionY);

        // --- LÓGICA DE ARRASTRE PARA EL GRUPO COMPLETO ---
        nodoEstado.setCursor(javafx.scene.Cursor.HAND);

        nodoEstado.setOnMousePressed(e -> {
            // Guardamos la distancia entre el grupo y el mouse usando coordenadas de la escena
            offsetArrastreX = nodoEstado.getLayoutX() - e.getSceneX();
            offsetArrastreY = nodoEstado.getLayoutY() - e.getSceneY();
            e.consume();
        });

        nodoEstado.setOnMouseDragged(e -> {
            // Movemos el grupo completo (el círculo y el texto se moverán juntos)
            nodoEstado.setLayoutX(e.getSceneX() + offsetArrastreX);
            nodoEstado.setLayoutY(e.getSceneY() + offsetArrastreY);
            e.consume();
        });

        nodoEstado.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.MIDDLE) {


                lienzo.getChildren().removeIf(nodo ->
                        nodoEstado.equals(nodo.getProperties().get("origen")) ||
                                nodoEstado.equals(nodo.getProperties().get("destino"))
                );


                lienzo.getChildren().remove(nodoEstado);

              
                if (estadoOrigenParaTransicion == nodoEstado) {
                    estadoOrigenParaTransicion = null;
                }
            }
            e.consume();
        });

        // 6. Finalmente, agregamos el grupo completo al lienzo
        lienzo.getChildren().add(nodoEstado);
    }
}
