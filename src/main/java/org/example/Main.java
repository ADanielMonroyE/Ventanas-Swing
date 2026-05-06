package org.example;

import org.example.controller.ControladorPrincipal;
import org.example.view.VentanaPrincipal;

public class Main {
    static void main() {

        VentanaPrincipal ventana = new VentanaPrincipal();
        ControladorPrincipal controlador = new ControladorPrincipal(ventana);
    }
}

