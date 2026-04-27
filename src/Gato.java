public class Gato extends Animal implements Vacunable, Asegurable {
    private boolean esEsterilizado;
    private String [] vacunas = new String[10];
    private int contadorVacunas;

    public Gato(String nombre, int edad, String nombreDueno, boolean esEsterilizado) {
        super(nombre, edad, nombreDueno);
        this.esEsterilizado = esEsterilizado;

    }

    @Override
    public double calcularCostoConsulta() {
        return 38_000;
    }

    @Override
    public double calcularPrimaSeguro() {
        return esEsterilizado ? 120_000 : 200_000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-GATO- " + nombre;
    }

    @Override
    public void registrarVacuna(String nombreVacuna) {
        if (contadorVacunas < vacunas.length) {
            vacunas[contadorVacunas] = nombreVacuna;
            contadorVacunas ++;
            System.out.println("Vacuna Aplicada: " + nombreVacuna);
        }else {
            System.out.println("Vacunas completas");
        }

    }

    @Override
    public int getVacunasAplicadas() {
        return contadorVacunas;
    }
}
