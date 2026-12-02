import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner input = new Scanner(System.in);

        System.out.print("Introduce el nombre del primer jugador: ");
        Player player1 = new Player(input.next());

        System.out.print("Introduce el nombre del segundo jugador: ");
        Player player2 = new Player(input.next());


        State state = State.INPROGRES;
        while (state == State.INPROGRES) {
            if (board.getTurn() == 1) {
                do {
                    board.showBoard();
                } while (!player1.playerShot(board, input));
            } else {
                do {
                    board.showBoard();
                } while (!player2.playerShot(board, input));
            }
            state = board.wins();
        }

        System.out.println();
        if (state == State.DRAFT) {
            System.out.println("Ningun ganador! Empate");
        } else {
            System.out.println("El ganador es: " + (state == State.PLAYER1 ? player1.getName() : player2.getName()));
        }
        board.showBoard();


    }
}