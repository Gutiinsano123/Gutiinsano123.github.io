public abstract class Canido {
    protected String nombre;
    protected int edad;
    protected double peso;

    public Canido(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    public abstract void acariciar(java.util.Scanner sc);
}
