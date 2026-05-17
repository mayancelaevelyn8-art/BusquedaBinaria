import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private Persona[] personas;

    public void ingresar() {
        System.out.print("Ingrese cantidad de Personas del listado: ");
        int n = sc.nextInt();
        sc.nextLine();
        personas = new Persona[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese Persona:");
            System.out.print("  Nombre: ");
            String nombre = sc.nextLine();
            int edad;
            do {
                System.out.print("  Edad: ");
                edad = sc.nextInt();
                sc.nextLine();
                if (edad < 0) System.out.println("  La edad no puede ser negativa.");
            } while (edad < 0);
            personas[i] = new Persona(nombre, edad);
        }
    }

    public void ejecutar() {
        BusquedaBinaria.ordenar(personas);

        System.out.print("Valor de la edad a buscar: ");
        int buscar = sc.nextInt();

        BusquedaBinaria.buscar(personas, buscar);
        sc.close();
    }
}