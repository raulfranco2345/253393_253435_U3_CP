/**
 * Árbol binario de búsqueda ordenado por número de asiento.
 * No permite números de asiento repetidos.
 */
public class ArbolBinario {

    public static final int EDAD_ADULTO_MAYOR = 60;

    private Nodo raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    /**
     * Indica si un número de asiento ya está ocupado.
     */
    public boolean existeAsiento(int numeroAsiento) {
        Nodo actual = raiz;
        while (actual != null) {
            int asientoActual = actual.getPasajero().getNumeroAsiento();
            if (numeroAsiento == asientoActual) {
                return true;
            }
            actual = (numeroAsiento < asientoActual)
                    ? actual.getIzquierdo()
                    : actual.getDerecho();
        }
        return false;
    }

    /**
     * Inserta un pasajero en el árbol.
     *
     * @return true si se insertó; false si el asiento ya estaba ocupado.
     */
    public boolean insertar(Pasajero pasajero) {
        if (existeAsiento(pasajero.getNumeroAsiento())) {
            return false;
        }
        raiz = insertarRecursivo(raiz, pasajero);
        return true;
    }

    private Nodo insertarRecursivo(Nodo nodo, Pasajero pasajero) {
        if (nodo == null) {
            return new Nodo(pasajero);
        }
        if (pasajero.getNumeroAsiento() < nodo.getPasajero().getNumeroAsiento()) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), pasajero));
        } else {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), pasajero));
        }
        return nodo;
    }

    /**
     * Muestra todos los pasajeros ordenados por asiento (recorrido inorden).
     */
    public void mostrarPasajeros() {
        System.out.println("\nAsiento\tNombre");
        System.out.println("-------------------------------");
        recorrerInorden(raiz);
    }

    private void recorrerInorden(Nodo nodo) {
        if (nodo != null) {
            recorrerInorden(nodo.getIzquierdo());
            System.out.println(nodo.getPasajero());
            recorrerInorden(nodo.getDerecho());
        }
    }

     @return //cantidad de adultos mayores encontrados.
     
    public int mostrarAdultosMayores() {
        System.out.println("\nAsiento\tNombre\t\t\tEdad");
        System.out.println("---------------------------------------");
        return recorrerAdultosMayores(raiz);
    }

    private int recorrerAdultosMayores(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        int contador = recorrerAdultosMayores(nodo.getIzquierdo());
        Pasajero pasajero = nodo.getPasajero();
        if (pasajero.getEdad() >= EDAD_ADULTO_MAYOR) {
            System.out.printf("%d\t%-20s\t%d%n",
                    pasajero.getNumeroAsiento(), pasajero.getNombre(), pasajero.getEdad());
            contador++;
        }
        contador += recorrerAdultosMayores(nodo.getDerecho());
        return contador;
    }
}
