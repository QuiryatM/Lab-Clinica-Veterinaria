public class Clinica implements Asegurable {
    private String nombreClinica;
    private String direccion;

    public Clinica(String nombreClinica, String direccion) {
        this.nombreClinica = nombreClinica;
        this.direccion = direccion;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 5_000_000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-CLINICA- " + nombreClinica;
    }
}
