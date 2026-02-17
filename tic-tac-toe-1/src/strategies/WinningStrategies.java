package strategies;

import enums.Symbol;
import models.Board;

public interface WinningStrategies {

    public boolean checkStrategy(Board board, int row, int col, Symbol symbol);

}
