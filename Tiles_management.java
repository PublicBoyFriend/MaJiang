package GameLogic;

import java.util.ArrayList;
import java.util.Collections;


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
            Tiles tile = new Tiles("Dong",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Xi",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Nan",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Bei",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Zhong",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Fa",0);
            list.add(tile);
        }

        for(int i = 0; i < 4; i++){
            Tiles tile = new Tiles("Bai",0);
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
        player.TilesInHand = NeatenTile(player.TilesInHand);
    }

    public static Tiles HandOutTile(Player player,ArrayList<Tiles> RemainingTilesList){//Hand out one tile to the player if it's his turn
        Tiles tile = RemainingTilesList.get(RemainingTilesList.size()-1);
        RemainingTilesList.remove(RemainingTilesList.size()-1);
        player.TilesInHand.add(tile);
        tile.setInHand(true);
        NeatenTile(player.TilesInHand);
        return tile;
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

    public static Tiles find(ArrayList<Tiles> tiles,Tiles tile){
        for(Tiles tiles1: tiles){
            if(tiles1.isSame(tile)){
                return tiles1;
            }
        }
        return null;
    }
}
