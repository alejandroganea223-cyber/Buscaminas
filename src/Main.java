import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Tablero tablero = new Tablero();
        ArrayList<Lectura> historial = new ArrayList<>();

        System.out.println(tablero);

        for (int turno = 1; turno <= 3; turno++) {
            System.out.println("Fila (0-9): ");
            int fila = input.nextInt();
            System.out.println("Columna (0-9): ");
            int columna = input.nextInt();

            boolean esMina = tablero.descubrir(fila, columna);
            Casilla c = tablero.getCasilla(fila, columna);

            String codigo = "F" + fila + "-C" + columna;
            double valor = esMina ? -1.0 : c.getMinasAlrededor();
            historial.add(new Lectura(codigo,valor));

            System.out.println(tablero);
            if (esMina) {
                System.out.println("!Boom¡ Has encontrado una mina.");
                break;
            }
        }

        System.out.println("--- Registro de jugadas ---");
        for (Lectura l : historial) {
            System.out.println(l);
        }

        input.close();
    }
}
