/**
 * Representa a un pasajero de la línea de autobuses.
 */
public class Pasajero {

    private final String nombre;
    private final int edad;
    private final int numeroAsiento;

    public Pasajero(String nombre, int edad, int numeroAsiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.numeroAsiento = numeroAsiento;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    @Override
    public String toString() {
        return numeroAsiento + "\t" + nombre;
    }
}
