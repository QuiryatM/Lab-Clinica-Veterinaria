public class Perro extends Animal implements Vacunable, Asegurable {
    private String raza;
    private String [] vacunas = new String[10];
    private int contadorVacunas;

    public Perro(String nombre, int edad, String nombreDueno, String raza) {
        super(nombre, edad, nombreDueno);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45_000 + (3000 * edad);
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80_000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-PERRO- " + nombre;
    }


    @Override
    public void registrarVacuna(String nombreVacuna) {
        if (contadorVacunas < vacunas.length) {
            vacunas[contadorVacunas] = nombreVacuna;
            contadorVacunas ++;
            System.out.println("Vacuna Aplicada " + nombreVacuna);
        }else {
            System.out.println("Vacunas completas");
        }

    }

    @Override
    public int getVacunasAplicadas() {
        return contadorVacunas;
    }
}
