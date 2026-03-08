/**
 * La clase SumaDescendent permite calcular la suma de todos
 * los números que se obtienen eliminando progresivamente
 * los dígitos iniciales de un número.
 */
public class SumaDescendent {
    private long num;

    /**
     * Constructor de la clase SumaDescendent.
     * @param num número que se quiere analizar
     */
    public SumaDescendent(long num) {
        this.num = num;
    }

    /**
     * Calcula la suma de los números generados al eliminar
     * progresivamente los dígitos iniciales del número original.
     * @return suma total de todos los números generados
     */
    public long suma() {
        long suma=0;
        String numS = String.valueOf(num);
        String numS2 = "";
        for (int i = 0; i < numS.length(); i++) {
            numS2 = numS.substring(i, numS.length());
            suma += Long.parseLong(numS2);
        }
        return suma;
    }
}
