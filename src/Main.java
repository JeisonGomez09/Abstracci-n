import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Nueva> listaAspirantes = new ArrayList<>();
        listaAspirantes.add(new Prueba("Juan Pérez", "Ingeniería de Sistemas", 85.5));
        listaAspirantes.add(new Prueba2("María Gómez", "Medicina", 4.2, true, true));
        listaAspirantes.add(new Prueba("Carlos Ruiz", "Arquitectura", 78.0));

        for (Nueva aspirante : listaAspirantes) {
            aspirante.imprimirDatos();
            aspirante.presentarDocumentos();
            System.out.println("Puntaje Final: " + aspirante.calcularPuntajeFinal());

            if (aspirante instanceof Ejemplo) {
                ((Ejemplo) aspirante).verificarActividades();
            }
            System.out.println("--------------------");
        }
    }
}
