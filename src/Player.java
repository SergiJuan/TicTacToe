import java.util.Scanner;

public class Player {
    private String name = "Jugador";
    private int id;

    public static final String PLAYER1_SYMBOL = "X";
    public static final String PLAYER2_SYMBOL = "O";

    private static int playerCount = 0;

    public Player() {
        playerCount++;
        id = playerCount;
        this.name = name + " " + playerCount;
    }

    public Player(String name) {
        playerCount++;
        id = playerCount;
        this.name = name;
    }

    public boolean playerShot(Board board, Scanner input) {
        String coords;

        System.out.print(name + ": " + "Introduce coordenada para poner la ficha (1,1): ");
        coords = input.next();
        String[] coordsArray = coords.split(",");



        try {
            if (!board.shoot(Integer.parseInt(coordsArray[0])-1, Integer.parseInt(coordsArray[1])-1, id)) {
                System.out.println("Error: Aquí ya se habia colocado una ficha antes");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Error: Posición incorrecta");
            return false;
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getSymbol() {
        return (getId()==1 ? "X" : "O");
    }
}
