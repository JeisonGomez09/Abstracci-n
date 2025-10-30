public abstract class Nueva {

    protected String nombre;
    protected String programaAcademico;

    public Nueva(String nombre, String programaAcademico) {
        this.nombre = nombre;
        this.programaAcademico = programaAcademico;
    }

    public abstract double calcularPuntajeFinal();

    public abstract void presentarDocumentos();

    public void imprimirDatos() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Programa: " + this.programaAcademico);
    }
}


