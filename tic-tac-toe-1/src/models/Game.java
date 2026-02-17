package models;

import enums.GameStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import strategies.ColumnWinningStrategy;
import strategies.DiagonalWinningStrategy;
import strategies.RowWinningStrategy;
import strategies.WinningStrategies;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {
    private Board board;
    Queue<Player> players;
    List<WinningStrategies> strategies;
    GameStatus gameStatus;

    public Game(int size, List<Player> players) {
        this.board = new Board(size);
        this.players = new LinkedList<>(players);
        this.strategies = Arrays.asList(
                new RowWinningStrategy(),
                new ColumnWinningStrategy(),
                new DiagonalWinningStrategy()
        );

        this.gameStatus = GameStatus.IN_PROGRESS;
    }

    public void makeMove(int row, int col) {

        if (gameStatus != GameStatus.IN_PROGRESS) {
            System.out.println("Game is already over.");
            return;
        }

        Player currentPlayer = players.poll();

        boolean movePlaced = board.placeMove(row, col, currentPlayer.getSymbol());

        if (!movePlaced) {
            System.out.println("Invalid Move! Try again.");
            players.offer(currentPlayer);
            return;
        }

        board.display();

        for (WinningStrategies strategy : strategies) {
            if (strategy.checkStrategy(board, row, col, currentPlayer.getSymbol())) {
                gameStatus = GameStatus.WIN;
                System.out.println(currentPlayer.getName() + " wins!");
                return;
            }
        }

        if (board.isFull()) {
            gameStatus = GameStatus.DRAW;
            System.out.println("Game is Draw!");
            return;
        }

        players.offer(currentPlayer);
    }

}
