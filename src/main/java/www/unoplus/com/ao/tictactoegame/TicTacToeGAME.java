/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package www.unoplus.com.ao.tictactoegame;

import java.util.Scanner;

/**
 *
 * @author gilso
 */

public class TicTacToeGAME {
    private static final char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };
    
    private static char currentPlayer = 'X';

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int moves = 0;
            
            do {
                printBoard();
                System.out.println("Jogador " + currentPlayer + ", escolha uma posicao: ");
                int position = scanner.nextInt();
                
                if (!isValidMove(position)) {
                    System.out.println("Movimento invalido, tente novamente.");
                    continue;
                }
                placeMove(position);
                moves++;
                
                if (checkWin()) {
                    printBoard();
                    System.out.println("Parabens! O jogador " + currentPlayer + " venceu!");
                    break;
                }
                
                if (moves == 9) {
                    printBoard();
                    System.out.println("Empate! O jogo terminou sem vencedores.");
                    break;
                }
                
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            } while (true);
        }
    }

    private static void printBoard() {
        System.out.println("\n");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

    private static boolean isValidMove(int position) {
        return switch (position) {
            case 1 -> board[0][0] >= ' ' && board[0][0] <= ' ';
            case 2 -> board[0][1] >= ' ' && board[0][1] <= ' ';
            case 3 -> board[0][2] >= ' ' && board[0][2] <= ' ';
            case 4 -> board[1][0] >= ' ' && board[1][0] <= ' ';
            case 5 -> board[1][1] >= ' ' && board[1][1] <= ' ';
            case 6 -> board[1][2] >= ' ' && board[1][2] <= ' ';
            case 7 -> board[2][0] >= ' ' && board[2][0] <= ' ';
            case 8 -> board[2][1] >= ' ' && board[2][1] <= ' ';
            case 9 -> board[2][2] >= ' ' && board[2][2] <= ' ';
            default -> false;
        };
    }

    private static void placeMove(int position) {
        switch (position) {
            case 1 -> board[0][0] = currentPlayer;
            case 2 -> board[0][1] = currentPlayer;
            case 3 -> board[0][2] = currentPlayer;
            case 4 -> board[1][0] = currentPlayer;
            case 5 -> board[1][1] = currentPlayer;
            case 6 -> board[1][2] = currentPlayer;
            case 7 -> board[2][0] = currentPlayer;
            case 8 -> board[2][1] = currentPlayer;
            case 9 -> board[2][2] = currentPlayer;
        }
    }

    private static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            // Verifica linhas
            if (board[i][0] == board[i][1] && board[i][1] == board[i][2] && board[i][0] != ' ') return true;
            // Verifica colunas
            if (board[0][i] == board[1][i] && board[1][i] == board[2][i] && board[0][i] != ' ') return true;
        }
        // Verifica diagonais
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2] && board[0][0] != ' ') return true;
        return board[0][2] == board[1][1] && board[1][1] == board[2][0] && board[0][2] != ' ';
    }
}
