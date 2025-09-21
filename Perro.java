import java.util.Random;
import java.util.Scanner;

public class Perro extends Canido {
    private int adorable;

    public Perro(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.adorable = new Random().nextInt(100) + 1;
    }

    @Override
    public void acariciar(Scanner sc) {
        System.out.println("Adorable: " + adorable);
        System.out.print("Ingrese un número entre 1 y 100: ");
        int num = sc.nextInt();
        if (num < adorable) {
            System.out.println("El personaje acaricia al perro " + nombre );
        } else {
            System.out.println("El perro " + nombre + " muerde al personaje");
        }
    }
}
