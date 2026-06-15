import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos seres vivos desea registrar?: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        SerVivo[] seres = new SerVivo[cantidad];

        for (int i = 0; i < cantidad; i++) {

            System.out.println("\nRegistro #" + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Tipo (Planta/Animal): ");
            String tipo = sc.nextLine();

            if (tipo.equalsIgnoreCase("Animal")) {
                seres[i] = new Animal(nombre, edad);
            } else if (tipo.equalsIgnoreCase("Planta")) {
                seres[i] = new Planta(nombre, edad);
            } else {
                System.out.println("Tipo no válido.");
                i--;
            }
        }

        System.out.println("\n===== SERES VIVOS REGISTRADOS =====");

        for (SerVivo ser : seres) {
            ser.mostrarInformacion();
            ser.realizarAccion(); // Polimorfismo
            System.out.println("---------------------");
        }

        sc.close();
    }
}