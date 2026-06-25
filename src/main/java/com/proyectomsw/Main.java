package com.proyectomsw;

import com.proyectomsw.database.ConexionDB;
import com.proyectomsw.gui.VentanaPrincipal;
import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 Iniciando FormalModel Sim...");

        // 1. Inicializamos la base de datos en segundo plano
        ConexionDB.conectar();

        // 2. Lanzamos la interfaz gráfica de JavaFX
        System.out.println("🖥️ Abriendo ventana principal...");
        Application.launch(VentanaPrincipal.class, args);

        // 3. Esto se ejecutará cuando el usuario cierre la ventana con la 'X'
        ConexionDB.desconectar();
        System.out.println("👋 Aplicación cerrada correctamente.");
    }
}