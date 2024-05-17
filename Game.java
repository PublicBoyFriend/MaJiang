package GameLogic;

import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    public ArrayList<Tiles> DroppedTiles;
    public ArrayList<Tiles> RemainingTiles;
    public Player player1;
    public Player player2;
    public Player player3;
    public Player player4;

    public void Initialize(){
    }

    public Game(){
    }
    public static void main(String args[]) {

        Game game = new Game();
        game.RemainingTiles = new ArrayList<>();
        game.DroppedTiles = new ArrayList<>();
        Tiles_management.createTiles(game.RemainingTiles);//initialize the game

        ArrayList<Tiles> TilesInHand1 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand2 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand3 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand4 = new ArrayList<>();

        game.player1 = new Player("Player1", TilesInHand1);
        game.player1.setTurn(true);
        game.player2 = new Player("Player2", TilesInHand2);
        game.player2.setTurn(false);
        game.player3 = new Player("Player3", TilesInHand3);
        game.player3.setTurn(false);
        game.player4 = new Player("Player4", TilesInHand4);
        game.player4.setTurn(false);

        ArrayList<Player> players = new ArrayList<>();
        players.add(game.player1);
        players.add(game.player2);
        players.add(game.player3);
        players.add(game.player4);

        Tiles_management.HandOutTiles(game.player1, game.RemainingTiles);
        Tiles_management.HandOutTiles(game.player2, game.RemainingTiles);
        Tiles_management.HandOutTiles(game.player3, game.RemainingTiles);
        Tiles_management.HandOutTiles(game.player4, game.RemainingTiles);



        while (!game.RemainingTiles.isEmpty()) {
            Player player = Player.curPlayer(players);
            Tiles_management.HandOutTile(player, game.RemainingTiles);
            player.printTiles();
            if (Hu.checkHu(player)) {
                System.out.println("You can win now, do you want to win? Please enter yes or no: ");
                Scanner scanner = new Scanner(System.in);
                String win = scanner.next();
                if (win.equals("yes")) {
                    System.out.println(player.getName() + "has won the game!");
                    break;
                } else if (win.equals("no")) {//如果输的都不是怎么办
                    if (PengGang.checkAnGang(player) > 0) {
                        System.out.println("You could AnGang, do you want that? Please enter yes or no?: ");
                        Scanner scanner1 = new Scanner(System.in);
                        String AnGang = scanner1.next();
                        if (AnGang.equals("yes")) {
                            PengGang.AnGang(player);
                        }else if(AnGang.equals("no")){
                            Tiles dropTile = player.DropTile();
                        }
                    }
                }
            }
        }
    }
}
