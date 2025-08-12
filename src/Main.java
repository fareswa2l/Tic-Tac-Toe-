import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        char[][] arr = new char[3][3];

        arr[0][0] = '1'; arr[0][1] = '2'; arr[0][2] = '3';
        arr[1][0] = '4'; arr[1][1] = '5'; arr[1][2] = '6';
        arr[2][0] = '7'; arr[2][1] = '8'; arr[2][2] = '9';

        printBoard(arr);

        while (true) {

            playerPlay(arr, 'X');
            printBoard(arr);
            if (checkWin(arr)) {
                System.out.println("Player X wins!");
                break;
            }
            if (checkDraw(arr)) {
                System.out.println("It's a draw!");
                break;
            }

            playerPlay(arr, 'O');
            printBoard(arr);
            if (checkWin(arr)) {
                System.out.println("Player O wins!");
                break;
            }
            if (checkDraw(arr)) {
                System.out.println("It's a draw!");
                break;
            }
        }
    }

    public static void playerPlay(char[][] arr, char playerSymbol) {
        while (true) {
            System.out.printf("Player %c, what is your next move? ", playerSymbol);
            String player = input.nextLine();

            if (!checkRange(player)) {
                System.out.println("You should enter a valid number.");
                continue;
            }

            char play = player.charAt(0);
            boolean validMove = false;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (arr[i][j] == play) {
                        arr[i][j] = playerSymbol;
                        validMove = true;
                        break;
                    }
                }
                if (validMove) {
                    break;
                }
            }

            if (!validMove) {
                System.out.println("This slot is unavailable, Try again!");
                continue;
            }

            break;
        }
    }

    public static boolean checkWin(char[][] arr) {
        for (int i = 0; i < 3; i++) {
            if (arr[i][0] == arr[i][1] && arr[i][1] == arr[i][2]) {
                return true;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (arr[0][j] == arr[1][j] && arr[1][j] == arr[2][j]) {
                return true;
            }
        }

        if (arr[0][0] == arr[1][1] && arr[1][1] == arr[2][2]) {
            return true;
        }

        if (arr[0][2] == arr[1][1] && arr[1][1] == arr[2][0]) {
            return true;
        }

        return false;
    }

    public static boolean checkDraw(char[][] arr) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] != 'X' && arr[i][j] != 'O') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void printBoard(char[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (j == 0) {
                    System.out.print("_" + arr[i][j] + "_");
                } else {
                    System.out.print("/_" + arr[i][j] + "_");
                }
            }
            System.out.println("\n");
        }
    }

    public static boolean checkRange(String player) {
        if (player.length() != 1) {
            return false;
        }
        char c = player.charAt(0);

        if (c >= '1' && c <= '9') {
            return true;
        }
        return false;
    }
}
