package strategies;

import enums.Symbol;
import models.Board;

public class ColumnWinningStrategy implements WinningStrategies {
    @Override
    public boolean checkStrategy(Board board, int row, int col, Symbol symbol) {
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getGrid()[row][i].getSymbol() != symbol) {
                return false;
            }
        }
        return true;
    }
}
