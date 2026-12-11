import java.util.Scanner;

public class PlayerAI extends Player {

    public PlayerAI() {
        super("IA");
    }


    @Override
    public boolean playerShot(Board board, Scanner input) {

        System.out.println("Turno de la IA...");
        shoot(input, board);

        return true;



    }

    public void shoot(Scanner input, Board board) {
        // First rule. If AI can win, then win
        if (applyRule1(board)) return;
        // Second rule. If AI can't win, then block other player.
        if (applyRule2(board)) return;
        // 3rd rule. Center position
        if (applyRule3(board)) return;
        // 4th rule. Random position
        randomShoot(board);
    }

    private boolean applyRule3(Board board) {
        System.out.println("[DEBUG]: Ejecutando REGLA 3");
        // 3rd rule. Center position
        if (board.shoot(1, 1, getId())) {
            return true;
        }
        return false;
    }

    private boolean applyRule2(Board board) {
        System.out.println("[DEBUG]: Ejecutando REGLA 2");
        // Second rule. If AI can't win, then block other player.
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (board.shoot(row, col, getId())) {
                    if (board.wins() == State.PLAYER2) {
                        board.shoot(row, col, getId());
                        return true;
                    } else {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private boolean applyRule1(Board board) {
        System.out.println("[DEBUG]: Ejecutando REGLA 1");
        // First rule. If AI can win, then win
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (board.shoot(row-1, col-1, getId())) {
                    System.out.println("1: Intento de disparo en " + (row-1) + " " + (col-1) + ". ");
                    if (board.wins() == State.PLAYER2) {
                        return true;
                    } else {
                        //board.empty(row, col);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private void randomShoot(Board board) {
        // 4th rule. Random position
        int row = 0, col = 0;
        /*do {
            row = (int) (Math.random() * Board.NUM_ROWS_COLS) + 1;
            col = (int) (Math.random() * Board.NUM_ROWS_COLS) + 1;
        } while (!board.isEmpty(row, col));*/
        board.shoot(row, col, getId());
    }
}