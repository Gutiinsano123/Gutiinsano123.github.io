import java.util.Random;
import java.util.Scanner;

public class Lobo extends Canido {
    private int agresividad;

    public Lobo(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.agresividad = new Random().nextInt(100) + 1;
    }

    @Override
    public void acariciar(Scanner sc) {
        System.out.println("Nivel de agresividad: " + agresividad);
        System.out.print("Ingrese un número entre 1 y 100: ");
        int num = sc.nextInt();
        if (num > agresividad) {
            System.out.println("El personaje acaricia al lobo " + nombre );
        } else {
            System.out.println("El lobo " + nombre + " muerde al personaje");
        }
    }
}
