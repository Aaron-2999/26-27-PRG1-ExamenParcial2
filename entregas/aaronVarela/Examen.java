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
        boolean continuar = true;
        do{
            imprimirMundo(mundo, posicionCursor);
            comprovarInput(posicionCursor, mundo, rangoMapa, continuar);
            limpiarPantalla();
        }while(continuar);

    }
    static void comprovarInput(int[] posicionCursor, int[][] mundo, int[] rangoMapa, boolean continuar) {
        final int FILA = 0;
        final int COLUMNA = 1;
        Scanner scanner = new Scanner(System.in);
        String input;
        input = scanner.next();
        int materialActual = 0;
        if(input.equals("w") && posicionCursor[FILA] > 0){
            posicionCursor[FILA]--;
        }else if(input.equals("s") && posicionCursor[FILA] < rangoMapa[FILA]-1){
            posicionCursor[FILA]++;
        }else if(input.equals("a") && posicionCursor[COLUMNA] > 0){
            posicionCursor[COLUMNA]--;
        }else if(input.equals("d") && posicionCursor[COLUMNA] < rangoMapa[COLUMNA]-1){
            posicionCursor[COLUMNA]++;
        }else if(input.equals("e")){
            mundo[posicionCursor[FILA]][posicionCursor[COLUMNA]] = materialActual;
        }else if(input.equals("q")){
            continuar = false;
        }else if(input.equals("0")){
            materialActual = 0;
        }else if(input.equals("1")){
            materialActual = 1;
        }else if(input.equals("2")){
            materialActual = 2;
        }else if(input.equals("3")){
            materialActual = 3;
        }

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
