package strategies;

import enums.Symbol;
import models.Board;

public class RowWinningStrategy implements WinningStrategies{

    @Override
    public boolean checkStrategy(Board board, int row, int col, Symbol symbol) {
        for (int j = 0; j < board.getSize(); j++) {
            if (board.getGrid()[row][j].getSymbol() != symbol) {
                return false;
            }
        }
        return true;
    }
}
