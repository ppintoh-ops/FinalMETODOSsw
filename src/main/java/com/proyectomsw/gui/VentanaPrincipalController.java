package com.proyectomsw.gui;

import com.proyectomsw.core.Proyecto;
import com.proyectomsw.database.ProyectoDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import java.util.List;
import java.util.Optional;

public class VentanaPrincipalController {

    @FXML private Label textoBienvenida;
    @FXML private ListView<Proyecto> listaProyectos;

    // Conectamos los nuevos botones
    @FXML private Button btnAbrir;
    @FXML private Button btnEliminar;

    @FXML
    public void initialize() {
        cargarProyectosEnLista();

        // Le decimos a la lista que "avise" cada vez que el usuario toca un elemento
        listaProyectos.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            // Si newValue no es nulo, significa que hay un proyecto seleccionado
            boolean haySeleccion = (newValue != null);

            // Habilitamos o deshabilitamos los botones según si hay selección
            btnAbrir.setDisable(!haySeleccion);
            btnEliminar.setDisable(!haySeleccion);
        });
    }

    @FXML
    public void crearProyecto(ActionEvent event) {
        TextInputDialog dialogo = new TextInputDialog("Nuevo Proyecto");
        dialogo.setTitle("Crear Proyecto");
        dialogo.setHeaderText("Inicializar nuevo modelo formal");
        dialogo.setContentText("Por favor, ingresa el nombre del proyecto:");

        Optional<String> resultado = dialogo.showAndWait();

        resultado.ifPresent(nombre -> {
            Proyecto nuevoProyecto = new Proyecto();
            nuevoProyecto.setNombre(nombre);
            nuevoProyecto.setDescripcion("Proyecto creado desde la interfaz gráfica.");

            if (ProyectoDAO.insertar(nuevoProyecto)) {
                textoBienvenida.setText("✅ Proyecto guardado exitosamente.");
                textoBienvenida.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");
                cargarProyectosEnLista();
            } else {
                textoBienvenida.setText("❌ Error al guardar el proyecto.");
                textoBienvenida.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");
            }
        });
    }

    // ACCIÓN: Cuando presionas "Eliminar Proyecto"
    @FXML
    public void eliminarProyecto(ActionEvent event) {
        // Obtenemos qué proyecto está seleccionado actualmente en la lista
        Proyecto seleccionado = listaProyectos.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            // Llamamos a nuestro DAO para borrarlo de SQLite
            if (ProyectoDAO.eliminar(seleccionado.getId())) {
                textoBienvenida.setText("🗑️ Proyecto '" + seleccionado.getNombre() + "' eliminado.");
                textoBienvenida.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #e67e22;"); // Color naranja
                cargarProyectosEnLista(); // Recargamos para que desaparezca
            }
        }
    }

    @FXML
    public void abrirProyecto(ActionEvent event) {
        Proyecto seleccionado = listaProyectos.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            try {
                // 1. Cargamos el nuevo diseño FXML del editor
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/EditorProyecto.fxml"));
                javafx.scene.Parent raiz = loader.load();

                // 2. Extraemos el controlador del editor y le pasamos el proyecto seleccionado
                EditorProyectoController controladorEditor = loader.getController();
                controladorEditor.setProyecto(seleccionado);

                // 3. Cambiamos la escena actual por la del editor
                javafx.stage.Stage escenario = (javafx.stage.Stage) btnAbrir.getScene().getWindow();
                escenario.setScene(new javafx.scene.Scene(raiz, 800, 600));

            } catch (Exception e) {
                textoBienvenida.setText("❌ Error al abrir el entorno de trabajo.");
                e.printStackTrace(); // Esto imprimirá el error exacto en la consola si algo falla
            }
        }
    }

    private void cargarProyectosEnLista() {
        listaProyectos.getItems().clear();
        List<Proyecto> proyectosGuardados = ProyectoDAO.obtenerTodos();
        listaProyectos.getItems().addAll(proyectosGuardados);
    }
}