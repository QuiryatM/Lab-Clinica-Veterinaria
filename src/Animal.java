public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String nombreDueno;

    public Animal(String nombre, int edad, String nombreDueno) {
        this.nombre = nombre;
        this.edad = edad;
        this.nombreDueno = nombreDueno;
    }

    public abstract double calcularCostoConsulta();

    public void ficha(){
        System.out.println("***Información***");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Propietario: " + nombreDueno);
        System.out.printf("Valor de la consulta: $%.0f%n", calcularCostoConsulta());
        System.out.println("===================================");
    }
}
