package GameLogic;

import java.util.ArrayList;
import java.util.Collections;

public class Tiles {
    public String type;//includes Wan Tong Tiao Dong Xi Nan Bei Zhong Fa Bai
    public int number;//the number from 1 to 9

    public Tiles(String type, int number){//if number = -1, it means it not a tile that contains a number
        this.type = type;
        this.number = number;
    }

    public String getType(){
        return type;
    }//return the type of the tile

    public int getNumber(){
        return number;
    }//return the number of the tile

    public void createTiles(ArrayList<Tiles> list){//this method used to create an original tile list which contains all tiles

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

    public void HandOutTiles(Player player,ArrayList<Tiles> RemainingTilesList){//Hand out 13 tiles at the beginning of the game to each player
        for (int i = 0; i < 13; i++){
            Tiles tile = RemainingTilesList.get(RemainingTilesList.size()-1);
            RemainingTilesList.remove(RemainingTilesList.size()-1);
            player.TilesInHand.add(tile);
        }
    }

    public void HandOutTile(Player player,ArrayList<Tiles> RemainingTilesList){//Hand out one tile to the player if it's his turn
        Tiles tile = RemainingTilesList.get(RemainingTilesList.size()-1);
        RemainingTilesList.remove(RemainingTilesList.size()-1);
        player.TilesInHand.add(tile);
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


    public ArrayList<Tiles> NeatenTile(ArrayList<Tiles> TilesInHand){//help player to neaten their tiles in their hand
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
                Wan.set(i, TilesInHand.get(i));
            }
        }
        sort(Wan);
        finishedTiles.addAll(Wan);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Tong")){
                Tong.set(i, TilesInHand.get(i));
            }
        }
        sort(Tong);
        finishedTiles.addAll(Tong);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Tiao")){
                Tiao.set(i, TilesInHand.get(i));
            }
        }
        sort(Tiao);
        finishedTiles.addAll(Tiao);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Dong")){
                Dong.set(i, TilesInHand.get(i));
            }
        }
        sort(Dong);
        finishedTiles.addAll(Dong);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Xi")){
                Xi.set(i, TilesInHand.get(i));
            }
        }
        sort(Xi);
        finishedTiles.addAll(Xi);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Nan")){
                Nan.set(i, TilesInHand.get(i));
            }
        }
        sort(Nan);
        finishedTiles.addAll(Nan);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Bei")){
                Bei.set(i, TilesInHand.get(i));
            }
        }
        sort(Bei);
        finishedTiles.addAll(Bei);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Zhong")){
                Zhong.set(i, TilesInHand.get(i));
            }
        }
        sort(Zhong);
        finishedTiles.addAll(Zhong);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Fa")){
                Fa.set(i, TilesInHand.get(i));
            }
        }
        sort(Fa);
        finishedTiles.addAll(Fa);

        for(int i = 0; i < TilesInHand.size();i++){
            if(TilesInHand.get(i).getType().equals("Bai")){
                Bai.set(i, TilesInHand.get(i));
            }
        }
        sort(Bai);
        finishedTiles.addAll(Bai);

        return finishedTiles;

    }

    public static void main(String args[]){
        ArrayList<Tiles> list = new ArrayList<>();
        Tiles tile1 = new Tiles("Wan",1);
        Tiles tile2 = new Tiles("Wan",1);
        Tiles tile3 = new Tiles("Wan",8);
        Tiles tile4 = new Tiles("Wan",5);
        Tiles tile5 = new Tiles("Wan",7);
        Tiles tile6 = new Tiles("Wan",8);
        list.add(tile1);
        list.add(tile2);
        list.add(tile3);
        list.add(tile4);
        list.add(tile5);
        list.add(tile6);
        for(int i = 0;i<list.size();i++){
            System.out.print(list.get(i).getNumber()+list.get(i).getType());
        }
        sort(list);
        for(int i = 0;i<list.size();i++){
            System.out.print(list.get(i).getNumber()+list.get(i).getType());
        }
    }
}
