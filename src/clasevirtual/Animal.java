package clasevirtual;
import java.util.Scanner;

public class Animal {
    private String especie;
    private String habitad;
    private int edad;
    public Animal(String especie, String habitad, int edad){
        this.especie = especie;
        this.habitad = habitad;
        this.edad = edad;
    }

    public Animal(){
        especie = "Perro";
        habitad = "Casa";
        edad = 5;
    }

    public void recibir(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la especie: ");
        especie = sc.nextLine();
        System.out.print("Ingrese el hábitat: ");
        habitad = sc.nextLine();
        System.out.print("Ingrese la edad: ");
        edad = sc.nextInt();
    }

    public void mostrarInformacion(){
        System.out.println("---- Información del Animal ----");
        System.out.println("Especie: " + especie);
        System.out.println("Hábitat: " + habitad);
        System.out.println("Edad: " + edad + " años");
    }
}
