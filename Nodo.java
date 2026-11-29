/**
 * Nodo del árbol binario. Almacena un pasajero y las referencias
 * a sus hijos izquierdo y derecho.
 */
public class Nodo {

    private final Pasajero pasajero;
    private Nodo izquierdo;
    private Nodo derecho;

    public Nodo(Pasajero pasajero) {
        this.pasajero = pasajero;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Nodo getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }

    public Nodo getDerecho() {
        return derecho;
    }

    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }
}
