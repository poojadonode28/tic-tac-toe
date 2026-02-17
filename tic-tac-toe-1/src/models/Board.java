package models;

import enums.Symbol;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Board {
    private int size;
    private Cell[][] grid;
    private int emptyCells;

    public Board(int size) {
        this.size = size;
        this.grid = new Cell[size][size];
        this.emptyCells = size*size;
        initializeBoard();
    }
    private void initializeBoard(){
        for(int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                grid[i][j]=new Cell(i,j);
            }
        }
    }

    public boolean placeMove(int row, int col, Symbol symbol){
        if(row<0 || col<0 || row>=size || col>=size){
            return false;
        }
        Cell cell=grid[row][col];
        if(!cell.isEmpty()){
            return false;
        }
        cell.setSymbol(symbol);
        emptyCells--;
        return true;
    }

    public void display(){
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                System.out.print(grid[i][j].getSymbol()==null?" - ":grid[i][j].getSymbol()+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public boolean isFull() {
        return emptyCells == 0;
    }





}
