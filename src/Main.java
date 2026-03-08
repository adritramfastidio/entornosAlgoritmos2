public class Main {
    public static void main(String[] args) {
        System.out.println("Ejercicio 1");
        SumaDescendent s1 = new SumaDescendent(4578);
        System.out.println("Su suma descendente es: " + s1.suma());

        System.out.println("Ejercicio 2");
        String[] c1 = new String[6];
        c1[0] = "HM"; c1[1] = "HH"; c1[2] = "HH"; c1[3] = "MM";  c1[4] = "MH"; c1[5] = "MM";
        String[] c2 = new String[5];
        c2[0] = "HM"; c2[1] = "HH"; c2[2] = "HH"; c2[3] = "MM";  c2[4] = "MH";
        Cablejat cab1 = new Cablejat(c1);
        System.out.println("C1-Se puede conectar: " + cab1.sePuedeConectar());
        Cablejat cab2 = new Cablejat(c2);
        System.out.println("C2-Se puede conectar: " + cab2.sePuedeConectar());

        System.out.println("Ejercicio 3");
        Polidivisible p1 = new Polidivisible(381654729);
        System.out.println("p1-Es polidivisible: " + p1.esPolidivisible());
        Polidivisible p2 = new Polidivisible(67);
        System.out.println("p2-Es polidivisible: " + p2.esPolidivisible());
    }
}
