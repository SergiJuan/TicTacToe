import java.util.Scanner;

public class Main {

    static Player player1;
    static Player player2;

    public static void main(String[] args) {
        Board board = new Board();
        Scanner input = new Scanner(System.in);

        System.out.println("""
                ¿Como vas a jugar?
                
                [1] Solo contra una IA
                [2] Yo contra un humano
                """);

        int seleccion;
        do {
            System.out.print("Escribe tu selección (1/2): ");
            seleccion = input.nextInt();
        } while (!(seleccion == 1 || seleccion == 2));


        if (seleccion == 2) {
            requestTwoPlayers(input);
        } else {
            requestModeAI(input);
        }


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
        if (state == State.DRAW) {
            System.out.println("Ningun ganador! Empate");
        } else {
            System.out.println("El ganador es: " + (state == State.PLAYER1 ? player1.getName() : player2.getName()));
        }
        board.showBoard();


    }

    private static void requestTwoPlayers(Scanner input) {
        System.out.print("Introduce el nombre del primer jugador: ");
        player1 = new Player(input.next());

        System.out.print("Introduce el nombre del segundo jugador: ");
        player2 = new Player(input.next());
    }

    private static void requestModeAI(Scanner input) {
        System.out.print("Introduce tu nombre: ");
        player1 = new Player(input.next());

        player2 = new PlayerAI();
    }
}