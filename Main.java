package gymAdamantium;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GimnasioServicio gym = new GimnasioServicio();

        int opcion;

        do {
            System.out.println("\n--- SISTEMA GYM ---");
            System.out.println("1. Registrar miembro");
            System.out.println("2. Consultar miembro");
            System.out.println("3. Mostrar todos");
            System.out.println("4. Renovar membresia");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    gym.registrarMiembro(nombre);
                    System.out.println("Miembro registrado.");
                    break;

                case 2:
                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine();
                    Miembro m = gym.buscarMiembro(buscar);

                    if (m != null)
                        System.out.println(m);
                    else
                        System.out.println("No encontrado.");
                    break;

                case 3:
                    for (Miembro miembro : gym.obtenerMiembros())
                        System.out.println("\n" + miembro);
                    break;

                case 4:
                    System.out.println("Nombre a renovar: ");
                    String renovar = sc.nextLine();

                    if (gym.renovarMembresia(renovar))
                        System.out.println("Membresia renovada.");
                    else
                        System.out.println("No encontrado.");
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }
}