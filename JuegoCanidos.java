import java.util.ArrayList;
import java.util.Scanner;

public class JuegoCanidos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Perro> perros = new ArrayList<>();
        ArrayList<Lobo> lobos = new ArrayList<>();
        int opcion;

        do {
            System.out.println("--- MENÚ ---");
            System.out.println("1. Crear perro");
            System.out.println("2. Crear lobo");
            System.out.println("3. Acariciar perro");
            System.out.println("4. Acariciar lobo");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadP = sc.nextInt();
                    System.out.print("Peso: ");
                    double pesoP = sc.nextDouble();
                    perros.add(new Perro(nombreP, edadP, pesoP));
                    System.out.println("Perro creado con éxito.");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreL = sc.nextLine();
                    System.out.print("Edad: ");
                    int edadL = sc.nextInt();
                    System.out.print("Peso: ");
                    double pesoL = sc.nextDouble();
                    lobos.add(new Lobo(nombreL, edadL, pesoL));
                    System.out.println("Lobo creado con éxito.");
                    break;

                case 3:
                    if (perros.isEmpty()) {
                        System.out.println("No hay perros creados.");
                    } else {
                        System.out.println("Seleccione un perro:");
                        for (int i = 0; i < perros.size(); i++) {
                            System.out.println((i+1) + ". " + perros.get(i).nombre);
                        }
                        int idxP = sc.nextInt() - 1;
                        if (idxP >= 0 && idxP < perros.size()) {
                            perros.get(idxP).acariciar(sc);
                        } else {
                            System.out.println("Opción inválida.");
                        }
                    }
                    break;

                case 4:
                    if (lobos.isEmpty()) {
                        System.out.println("No hay lobos creados.");
                    } else {
                        System.out.println("Seleccione un lobo:");
                        for (int i = 0; i < lobos.size(); i++) {
                            System.out.println((i+1) + ". " + lobos.get(i).nombre);
                        }
                        int idxL = sc.nextInt() - 1;
                        if (idxL >= 0 && idxL < lobos.size()) {
                            lobos.get(idxL).acariciar(sc);
                        } else {
                            System.out.println("Opción inválida.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del juego...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
