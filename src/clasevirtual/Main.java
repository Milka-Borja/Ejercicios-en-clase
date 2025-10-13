package clasevirtual;

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Animal();
        System.out.println("Animal creado con valores por defecto:");
        animal1.mostrarInformacion();

        Animal animal2 = new Animal();
        System.out.println("\nAhora ingrese los datos del segundo animal:");
        animal2.recibir();
        animal2.mostrarInformacion();
    }
}
