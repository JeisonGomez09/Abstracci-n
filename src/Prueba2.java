public class Prueba2 extends Nueva implements Ejemplo {

    private double promedioAcademico;
    private boolean tieneDeportes, tieneVoluntariado;

    public Prueba2(String nombre, String programaAcademico, double promedioAcademico, boolean tieneDeportes, boolean tieneVoluntariado) {
        super(nombre, programaAcademico);
        this.promedioAcademico = promedioAcademico;
        this.tieneDeportes = tieneDeportes;
        this.tieneVoluntariado = tieneVoluntariado;
    }

    @Override
    public double calcularPuntajeFinal() {
        return this.promedioAcademico + calcularPuntosExtra();
    }

    @Override
    public void presentarDocumentos() {
        System.out.println("El aspirante " + nombre + " presenta el certificado de notas de su universidad anterior.");
    }

    @Override
    public double calcularPuntosExtra() {
        double puntos = 0;
        if (tieneDeportes) puntos += 0.5;
        if (tieneVoluntariado) puntos += 0.8;
        return puntos;
    }

    @Override
    public void verificarActividades() {
        System.out.println("Verificando actividades extracurriculares del aspirante " + nombre + "...");
    }
}
