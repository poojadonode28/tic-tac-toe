package strategies;

import enums.Symbol;
import models.Board;

public class DiagonalWinningStrategy implements WinningStrategies{
    @Override
    public boolean checkStrategy(Board board, int row, int col, Symbol symbol) {
        int size = board.getSize();

        // Primary Diagonal
        if (row == col) {
            for (int i = 0; i < size; i++) {
                if (board.getGrid()[i][i].getSymbol() != symbol) {
                    return false;
                }
            }
            return true;
        }

        // Secondary Diagonal
        if (row + col == size - 1) {
            for (int i = 0; i < size; i++) {
                if (board.getGrid()[i][size - 1 - i].getSymbol() != symbol)
                    return false;
            }
            return true;
        }

        return false;
    }
}
