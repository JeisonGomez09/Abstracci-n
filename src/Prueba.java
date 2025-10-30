public class Prueba extends Nueva {

    private double puntajeExamen;

    public Prueba(String nombre, String programaAcademico, double puntajeExamen) {
        super(nombre, programaAcademico);
        this.puntajeExamen = puntajeExamen;
    }

    public Prueba(String nombre, String programaAcademico) {
        super(nombre, programaAcademico);
    }

    @Override
    public double calcularPuntajeFinal() {
        // Un bachiller solo se basa en su puntaje del examen.
        return this.puntajeExamen;
    }

    @Override
    public void presentarDocumentos() {
        System.out.println("El aspirante " + nombre + " presenta el diploma de bachiller.");
    }
}
