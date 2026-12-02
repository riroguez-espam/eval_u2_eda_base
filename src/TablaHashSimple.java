public class TablaHashSimple {
    private EntradaHash[] tabla;
    private int capacidad;

    public TablaHashSimple(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += (int) clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

    public void insertar(String clave, String valor) {
        int indice = calcularIndice(clave);
        if (tabla[indice] == null || tabla[indice].clave.equals(clave)) {
            tabla[indice] = new EntradaHash(clave, valor);
        }
    }

    public void insertarConjunto(String[] claves, String[] valores) {
        if (claves == null || valores == null || claves.length != valores.length) {
            return;
        }
        for (int i = 0; i < claves.length; i++) {
            insertar(claves[i], valores[i]);
        }
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            if (tabla[i] != null) {
                System.out.println("Cubeta [" + i + "]: " + tabla[i].clave + " -> " + tabla[i].valor);
            } else {
                System.out.println("Cubeta [" + i + "]: vacia");
            }
        }
    }
}
