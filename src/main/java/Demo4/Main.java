package Demo4;

import Demo4.controller.ControladorPrincipal;
import Demo4.view.VentanaPrincipal;

public class Main {
    static void main() {
        VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
        ControladorPrincipal controladorPrincipal = new ControladorPrincipal(ventanaPrincipal);
    }
}
