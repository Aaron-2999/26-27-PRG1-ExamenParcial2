import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] documento = {
                "Tortilla de patatas",
                "",
                "4 huevos",
                "3 patatas",
                "1 cebolla",
                "Pelar y cortar las patatas y la cebolla.",
                "Freírlas a fuego lento.",
                "Batir los huevos y mezclar.",
                "Cuajar por los dos lados.",
                ""
        };

    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
