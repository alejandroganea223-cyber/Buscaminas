import java.util.Random;

public class Tablero {
    private Casilla[][] board;;
    private Random random;

    public Tablero() {
        board = new Casilla[10][10];
        random = new Random();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                board[row][col] = new Casilla();
            }
        }

        colocarMina(10);
        calcularMinasAlrededor();
    }

    private void posicionMina() {
        boolean colocada = false;
        while (!colocada) {
            int row = random.nextInt(board.length);
            int col = random.nextInt(board[row].length);

            if (!board[row][col].isMina()) {
                board[row][col].setMina(true);
                colocada = true;
            }
        }
    }

    public void colocarMina(int totalMinas) {
        int limite = Math.min(totalMinas, board.length * board[0].length);
        for (int i = 0; i < limite; i++) {
            posicionMina();
        }
    }

    public void calcularMinasAlrededor() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (!board[row][col].isMina()) {
                    int contador = 0;
                    for (int dr = -1; dr <= 1; dr++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            if (dr == 0 && dc == 0) {
                                continue;
                            }
                            int nr = row + dr;
                            int nc = col +dc;

                            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[nr].length) {
                                if (board[nr][nc].isMina()) {
                                    contador++;
                                }
                            }
                        }
                    }
                    board[row][col].setMinasAlrededor(contador);
                }
            }
        }
    }

    public boolean descubrir(int row, int col) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
            return false;
        }
        board[row][col].setDescubierta(true);
        return board[row][col].isMina();
    }

    public Casilla getCasilla(int row, int col) {
        return board[row][col];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                sb.append(board[row][col]).append(" ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
