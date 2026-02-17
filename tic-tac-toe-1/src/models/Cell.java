package models;

import enums.Symbol;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cell {
    private int row;
    private int col;
    private Symbol symbol;

    Cell(int row,int col){
        this.row=row;
        this.col=col;
    }

    public boolean isEmpty() {
        return symbol == null;
    }
}
