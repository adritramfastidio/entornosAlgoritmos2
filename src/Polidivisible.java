import static java.lang.Integer.parseInt;

/**
 * Un número es polidivisible si al ir eliminando su última
 * cifra progresivamente, cada número obtenido es divisible
 * por la cantidad de dígitos que tiene.
 */
public class Polidivisible {
    private long num;

    /**
     * Constructor de la clase Polidivisible.
     *
     * @param num número que se desea comprobar si es polidivisible
     */
    public Polidivisible(long num) {
        this.num = num;
    }

    /**
     * Comprueba si el número almacenado es polidivisible.
     * El método va recortando el número y comprueba
     * si cada versión del número es divisible
     * por su número de dígitos.
     * Si alguna de las comprobaciones falla medidas por el chivato,
     * el número no es polidivisible.
     * @return true si el número es polidivisible,
     * false en caso contrario
     */
    public boolean esPolidivisible() {
        int chivato = 0;
        String numS =  String.valueOf(num);
        String numS2 = "";
        int num2 = 0;
        for (int i = 0; i < numS.length(); i++) {
            numS2 = numS.substring(0, numS.length()-i);
            num2 = parseInt(numS2);
            if (num2 % (numS.length()-i) != 0) {
                chivato++;
            }
        }
        if (chivato != 0) {
            return false;
        } else {
            return true;
        }
    }
}
