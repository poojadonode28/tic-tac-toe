import enums.Symbol;
import models.Board;
import models.Game;
import models.Player;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main{
    public static void main(String[]  args) {
        Player p1 = new Player("Pooja", Symbol.X);
        Player p2 = new Player("Kush", Symbol.O);

        Game game = new Game(3, Arrays.asList(p1, p2));

        game.makeMove(0, 0);
        game.makeMove(1, 0);
        game.makeMove(0, 1);
        game.makeMove(1, 1);
        game.makeMove(0, 2);
    }
}
