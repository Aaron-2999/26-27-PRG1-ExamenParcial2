    import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int FILA = 0;
        final int COLUMNA = 1;
        
        int [][] mundo;
        int[] rangoMapa;
        int [] posicionCursor = {0, 0};
        System.out.println("Cuantas filas y columnas quieres que tenga el mapa?");
        rangoMapa = new int[]{scanner.nextInt(), scanner.nextInt()};
        mundo = new int[rangoMapa[FILA]][rangoMapa[COLUMNA]];

        do{
            imprimirMundo(mundo, posicionCursor);
            limpiarPantalla();
        }while(true);

    }
        
    static void imprimirMundo(int[][] mundo, int[] posicionCursor) {
        final int FILA = 0;
        final int COLUMNA = 1;
        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        final String CURSOR = "<0>";
        int[] contadorMateriales = new int[materiales.length];
        for (int fila = 0; fila < mundo.length; fila++) {
            for (int columna = 0; columna < mundo[fila].length; columna++) {
                if (fila == posicionCursor[FILA] && columna == posicionCursor[COLUMNA]) {
                    System.out.print(CURSOR);
                } else {
                    System.out.print(mosaicos[mundo[fila][columna]]);
                    contadorMateriales[mundo[fila][columna]]++;
                }
            }
            System.out.println();
        }
        System.out.println("Contador de materiales:");
        for (int i = 0; i < materiales.length; i++) {
            System.out.println(materiales[i] + ": " + contadorMateriales[i]);
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
