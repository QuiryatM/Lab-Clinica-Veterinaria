//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Animal perro1 = new Perro("Kim", 4, "Quiryat", "Meztizo");
        Animal gato1 = new Gato("Luna", 2, "Camilo", true);
        Animal ave1 = new Ave("Piolin", 2, "Leider", 200);
        Animal conejo1 = new Conejo("Bugs", 1, "Camilo");

        Clinica clinica1 = new Clinica("Huellitas", "Bogota DC");

        Animal[] animals = {
                perro1, gato1, ave1, conejo1
        };

        Asegurable[] asegurables = {
                (Asegurable) perro1,
                (Asegurable) gato1,
                        clinica1};

//        perro1.ficha();
//        gato1.ficha();
//        ave1.ficha();
//        conejo1.ficha();

        for (Animal a: animals){
            a.ficha();
        }

        ((Vacunable) perro1).registrarVacuna("Rabia");
        ((Vacunable) perro1).registrarVacuna("Parvovirus");
        System.out.println("Vacunas Aplicadas: " + ((Vacunable) perro1).getVacunasAplicadas());
        System.out.println("===================================");

        ((Vacunable) gato1).registrarVacuna("Panleucopenia");
        ((Vacunable) gato1).registrarVacuna("Leucemia Felina");
        System.out.println("Vacunas Aplicadas: " + ((Vacunable) gato1).getVacunasAplicadas());
        System.out.println("===================================");



        for (Asegurable b: asegurables){
            System.out.println(b.obtenerNumeroPoliza() + " - Prima: " + b.calcularPrimaSeguro());
        }


//        System.out.println(((Asegurable) perro1).obtenerNumeroPoliza() + " - Prima: " + ((Asegurable) perro1).calcularPrimaSeguro());
//        System.out.println(((Asegurable) gato1).obtenerNumeroPoliza() + " - Prima: " + ((Asegurable) gato1).calcularPrimaSeguro());
//        System.out.println(clinica1.obtenerNumeroPoliza() + " - Prima: " + clinica1.calcularPrimaSeguro());


    }
}