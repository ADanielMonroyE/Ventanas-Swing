package Demo5;

import Demo5.controller.ControladorPrincipal;
import Demo5.view.VentanaPrincipal;

public class Main {
    static void main() {
        VentanaPrincipal ventanaPrincipal= new VentanaPrincipal();
        ControladorPrincipal controladorPrincipal = new ControladorPrincipal(ventanaPrincipal);
    }

}
