public class Board {

    char[][] board = new char[3][3];
    private int turn = 2;

    public Board() {

        // RELLENAR
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[1].length; j++) {
                board[i][j] = '-';

            }
        }
    }

    public boolean shoot(int row, int col, int player) {
        if (board[row][col] == '-') {
            board[row][col] = (player==1 ? 'X' : 'O');
            return true;
        }
        return false;
    }

    public void showBoard() {
        System.out.println("  1 2 3");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[1].length; j++) {
                if (j == 0) {
                    System.out.print(i+1 + " "+board[i][j]);
                } else {
                    System.out.print(" "+board[i][j]);
                }

            }
            System.out.println(" ");
        }
    }


    public void changeTurn() {
        if (turn == 1) {
            turn = 2;
        } else {
            turn = 1;
        }
    }

    private int playCount = 0;
    public State wins() {
        if (playCount <= 9) {
            playCount++;
        } else {
            return State.DRAFT;
        }

        int acumPlayer1 = 0;
        int acumPlayer2 = 0;

        for (int i = 0; i<board.length;i++) {
            for (int j = 0; j<board.length;j++) {
                if (board[i][j] == 'X') {
                    acumPlayer1++;
                }
                if (board[i][j] == 'O') {
                    acumPlayer2++;
                }
                if (acumPlayer1 == 3) {
                    return State.PLAYER1;
                }
                if (acumPlayer2 == 3) {
                    return State.PLAYER2;
                }
            }
            acumPlayer1 = 0;
            acumPlayer2 = 0;
        }

        for (int i = 0; i<board.length;i++) {
            for (int j = 0; j<board.length;j++) {
                if (board[j][i] == 'X') {
                    acumPlayer1++;
                }
                if (board[j][i] == 'O') {
                    acumPlayer2++;
                }
                if (acumPlayer1 == 3) {
                    return State.PLAYER1;
                }
                if (acumPlayer2 == 3) {
                    return State.PLAYER2;
                }
            }
            acumPlayer1 = 0;
            acumPlayer2 = 0;
        }

        if ((board[0][0] == 'X' && board[1][1] == 'X' && board[2][2] == 'X') || (board[0][2] == 'X' && board[1][1] == 'X' && board[2][0] == 'X')) {
            return State.PLAYER1;
        }

        if ((board[0][0] == 'O' && board[1][1] == 'O' && board[2][2] == 'O') || (board[0][2] == 'O' && board[1][1] == 'O' && board[2][0] == 'O')) {
            return State.PLAYER2;
        }

        return State.INPROGRES;
    }

    public int getTurn() {
        changeTurn();
        return turn;
    }
}
