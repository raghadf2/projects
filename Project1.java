package Projects;

import java.util.Random;
import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //player and computer name
        System.out.println("Enter you name ");
        String playerName = input.nextLine();
        String computerName = "Bot";


        //the board
        char[][] board = {{'1', '2', '3'},{'4', '5', '6'},{'7', '8', '9'}};

        //game stat
        System.out.println("GAME STARTED");
        System.out.println(" ");


        boolean gameRunning = true;
        int moves =0;

        while(gameRunning){

            playerMove(input,board);
            printBoard(board);
            moves++;

            if(checkWinner(board, 'X')){
                System.out.println(playerName + " wins!");
                break;
            }

            if(moves == 9){
                System.out.println("Draw!");
                break;
            }

            computerMove(board, computerName);
            printBoard(board);
            moves++;


            if(checkWinner(board, 'O')){
                System.out.println(computerName + " wins!");
                break;
            }

            if(moves == 9){
                System.out.println("Draw!");
                break;
            }
        }


    }// main method

    //to print the board
    public static void printBoard(char[][] board){
        for (int i = 0; i < 3; i++) {
            System.out.println("-------------");
            for (int j = 0; j < 3; j++) {
                System.out.print("| " + board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------");
    }

    //when player move
    public static void playerMove(Scanner input , char[][] board){
        int row,col;
        int pos;
        while(true){
            System.out.println("input position [form 1 to 9]: ");
            pos = input.nextInt();

            row = (pos - 1) /3;
            col = (pos - 1) %3;

            if(board[row][col] >= '1' && board[row][col] <= '9'){
                board[row][col] = 'X';
                break;
            }else{
                System.out.println("This position is taken, try again");
            }
        }

    }

    //when computer move
    public static void computerMove(char[][] board, String computerName){
        Random rand = new Random();

        int pos;
        int row,col;

        while(true){
            pos = rand.nextInt(9) + 1;

            row = (pos - 1) /3;
            col = (pos - 1) %3;

            if(board[row][col] >= '1' && board[row][col] <= '9'){
                board[row][col] = 'O';
                break;
            }
        }
        System.out.println(computerName+ " played!");
    }

    //check
    public static boolean checkWinner(char[][] board, char player){
        for(int i =0;i<3;i++){
            if(board[i][0] == player && board[i][1] == player && board[i][2] == player){
                return true;
            }
        }

        for(int i =0;i<3;i++){
            if(board[0][i] == player && board[1][i] == player && board[2][i] == player){
                return true;
            }
        }

        if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }

        if(board[0][2] == player && board[1][1] == player && board[2][0] == player){
            return true;
        }

        return false;
    }























}
