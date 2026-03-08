/**
 * Clase para el comprobar las conexiones de
 * los cableados.
 */
public class Cablejat {
    String[] c1;

    /**
     * Constructor de la clase Cablejat.
     *
     * @param c1 array de strings que contienen las entradas
     * de los cables
     */
    public Cablejat(String[] c1) {
        this.c1 = c1;
    }

    /**
     * Comprueba si los cables introducidos se pueden contectar.
     * El método suma a las variables h y m las veces que aparecen
     * para finalmente compararlos.
     * @return true si h == m,
     * false en caso contrario
     */
    public boolean sePuedeConectar() {
        boolean res = false;
        int h = 0;
        int m = 0;
        for (int i = 0; i < c1.length; i++) {
            if (c1[i].toUpperCase().equals("MM")) {
                m += 2;
            }
            if (c1[i].toUpperCase().equals("MH") || c1[i].toUpperCase().equals("HM")) {
                h += 1;
                m += 1;
            }
            if (c1[i].toUpperCase().equals("HH")) {
                h += 2;
            }
        }
        if (h == m) {
            res = true;
        }
        return res;
    }
}
