package GameLogic;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class Tiles_management {
    public static void createTiles(ArrayList<Tiles> list){//this method used to create an original tile list which contains all tiles

        for(int i = 1; i < 10; i++){
            for(int j = 0; j < 4;j++){
                Tiles tile = new Tiles("Wan",i);
                list.add(tile);
            }
        }

        for(int i = 1; i < 10; i++){
            for(int j = 0; j < 4;j++){
                Tiles tile = new Tiles("Tiao",i);
                list.add(tile);
            }
        }

        for(int i = 1; i < 10; i++){
            for(int j = 0; j < 4;j++){
                Tiles tile = new Tiles("Tong",i);
                list.add(tile);
            }
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Dong",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Xi",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Nan",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Bei",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Zhong",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Fa",-1);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Bai",-1);
            list.add(tile);
        }

        Collections.shuffle(list);//shuffle the  tiles

    }

    public static void HandOutTiles(Player player,ArrayList<Tiles> RemainingTilesList){//Hand out 13 tiles at the beginning of the game to each player
        for (int i = 0; i < 13; i++){
            Tiles tile = RemainingTilesList.get(RemainingTilesList.size()-1);
            RemainingTilesList.remove(RemainingTilesList.size()-1);
            player.TilesInHand.add(tile);
            tile.setInHand(true);
        }
        NeatenTile(player.TilesInHand);
    }

    public static void HandOutTile(Player player,ArrayList<Tiles> RemainingTilesList){//Hand out one tile to the player if it's his turn
        Tiles tile = RemainingTilesList.get(RemainingTilesList.size()-1);
        RemainingTilesList.remove(RemainingTilesList.size()-1);
        player.TilesInHand.add(tile);
        tile.setInHand(true);
        NeatenTile(player.TilesInHand);
    }

    public static void sort(ArrayList<Tiles> list) {//sort the tiles in same type according to the number
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getNumber() < list.get(minIndex).getNumber()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Tiles temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }

    public static ArrayList<Tiles> NeatenTile(ArrayList<Tiles> TilesInHand){//help player to neaten their tiles in their hand
        ArrayList<Tiles> finishedTiles = new ArrayList<>();

        ArrayList<Tiles> Wan = new ArrayList<>();
        ArrayList<Tiles> Tong = new ArrayList<>();
        ArrayList<Tiles> Tiao = new ArrayList<>();
        ArrayList<Tiles> Dong = new ArrayList<>();
        ArrayList<Tiles> Xi = new ArrayList<>();
        ArrayList<Tiles> Nan = new ArrayList<>();
        ArrayList<Tiles> Bei = new ArrayList<>();
        ArrayList<Tiles> Zhong = new ArrayList<>();
        ArrayList<Tiles> Fa = new ArrayList<>();
        ArrayList<Tiles> Bai = new ArrayList<>();

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Wan")){
                Wan.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Tong")){
                Tong.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Tiao")){
                Tiao.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Dong")){
                Dong.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Xi")){
                Xi.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Nan")){
                Nan.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Bei")){
                Bei.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Zhong")){
                Zhong.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Fa")){
                Fa.add(TilesInHand.get(i));
            }else if(TilesInHand.get(i).getType().equals("Bai")){
                Bai.add(TilesInHand.get(i));
            }
        }
        sort(Wan);
        finishedTiles.addAll(Wan);

        sort(Tong);
        finishedTiles.addAll(Tong);

        sort(Tiao);
        finishedTiles.addAll(Tiao);

        finishedTiles.addAll(Dong);

        finishedTiles.addAll(Xi);

        finishedTiles.addAll(Nan);

        finishedTiles.addAll(Bei);

        finishedTiles.addAll(Zhong);

        finishedTiles.addAll(Fa);

        finishedTiles.addAll(Bai);

        return finishedTiles;

    }

    public class Tiles_managementTest {
        private ArrayList<Tiles> allTiles;
        private ArrayList<Player> players;
        private Player player1;
        private Player player2;

        @Before
        public void setUp() {
            allTiles = new ArrayList<>();
            Tiles_management.createTiles(allTiles);

            player1 = new Player("Alice", new ArrayList<>());
            player2 = new Player("Bob", new ArrayList<>());

            players = new ArrayList<>();
            players.add(player1);
            players.add(player2);
        }

        @Test
        public void testCreateTiles() {
            assertEquals(136, allTiles.size()); // Total number of tiles should be 136

            // Check if there are exactly 4 "Wan" tiles with number 1
            long wanCount = allTiles.stream()
                    .filter(tile -> tile.getType().equals("Wan") && tile.getNumber() == 1)
                    .count();
            assertEquals(4, wanCount);
        }

        @Test
        public void testHandOutTiles() {
            Tiles_management.HandOutTiles(player1, allTiles);
            assertEquals(13, player1.TilesInHand.size());
            assertEquals(123, allTiles.size()); // 136 - 13

            for (Tiles tile : player1.TilesInHand) {
                assertTrue(tile.inHand);
            }
        }

        @Test
        public void testHandOutTile() {
            Tiles_management.HandOutTiles(player1, allTiles); // Give 13 tiles first
            Tiles_management.HandOutTile(player1, allTiles); // Give one more tile

            assertEquals(14, player1.TilesInHand.size());
            assertEquals(122, allTiles.size()); // 136 - 13 - 1

            Tiles lastTile = player1.TilesInHand.get(player1.TilesInHand.size() - 1);
            assertTrue(lastTile.inHand);
        }

        @Test
        public void testNeatenTile() {
            // Hand out 13 tiles to player1 first
            Tiles_management.HandOutTiles(player1, allTiles);

            ArrayList<Tiles> neatTiles = Tiles_management.NeatenTile(player1.TilesInHand);

            // Check if tiles are sorted and grouped correctly
            assertFalse(neatTiles.isEmpty());
            assertTrue(neatTiles.size() >= 13); // At least 13 tiles

            // Check grouping and sorting manually (example for "Wan" tiles)
            for (int i = 0; i < neatTiles.size() - 1; i++) {
                if (neatTiles.get(i).getType().equals("Wan") && neatTiles.get(i + 1).getType().equals("Wan")) {
                    assertTrue(neatTiles.get(i).getNumber() <= neatTiles.get(i + 1).getNumber());
                }
            }
        }
    }
}
