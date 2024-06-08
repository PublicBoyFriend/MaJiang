package GameLogic;

import org.junit.Test;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Scanner;

public class PengGang {

    public static int checkUnUsedNumber(ArrayList<Tiles> list, Tiles tile){
        int number = 0;
        for(Tiles tile1:list){
            if(tile1.isSame(tile) & !tile1.getUsed() & tile1.getInHand()){
                number++;
            }
        }
        return number;
    }

    public static boolean checkPeng(Player player,Tiles tile){
        if(checkUnUsedNumber(player.TilesInHand, tile) == 2 || checkUnUsedNumber(player.TilesInHand, tile) == 3){
            return true;
        }else{
            return false;
        }
    }

    public static boolean checkMingGang(Player player,Tiles tile){// this method is used to check gang when other player drop a tile
        if(checkUnUsedNumber(player.TilesInHand, tile) == 3){
            return true;
        }else{
            return false;
        }
    }

    public static int checkAnGang(Player player){//this method is used to check Gang for the player own tiles
        int number = 0;//可以有好几个暗杠 让玩家自己选
        for(Tiles tile: player.TilesInHand) {
            if (checkUnUsedNumber(player.TilesInHand, tile) == 4) {
                number++;
            }
        }

        return number/4;
    }

    public static void Peng(Player player, Tiles tile){
        player.TilesInHand.add(tile);
        player.TilesInHand = Tiles_management.NeatenTile(player.TilesInHand);
        int pointer = -1;
        for(Tiles tile1: player.TilesInHand){
            pointer++;
            if(tile1.isSame(tile)){
                tile1.setInHand(false);
                player.TilesInHand.get(pointer+1).setInHand(false);
                player.TilesInHand.get(pointer+2).setInHand(false);
                player.PengTiles.add(tile1);
                player.PengTiles.add(player.TilesInHand.get(pointer+1));
                player.PengTiles.add(player.TilesInHand.get(pointer+2));
                player.three++;
                break;
            }
        }
    }

    public static void MingGang(Player player, Tiles tile){
        player.TilesInHand.add(tile);
        player.TilesInHand = Tiles_management.NeatenTile(player.TilesInHand);
        int pointer = -1;
        for(Tiles tile1: player.TilesInHand){
            pointer++;
            if(tile1.isSame(tile)){
                tile1.setInHand(false);
                player.TilesInHand.get(pointer+1).setInHand(false);
                player.TilesInHand.get(pointer+2).setInHand(false);
                player.TilesInHand.get(pointer+3).setInHand(false);
                player.GangTiles.add(tile1);
                player.GangTiles.add(player.TilesInHand.get(pointer+1));
                player.GangTiles.add(player.TilesInHand.get(pointer+2));
                player.GangTiles.add(player.TilesInHand.get(pointer+3));
                player.three++;
                break;
            }
        }
    }

    public static Tiles AnGang(Player player,Tiles tile){//return the tiles that the current player choose to AnGang
        player.TilesInHand.add(tile);
        player.TilesInHand = Tiles_management.NeatenTile(player.TilesInHand);
        int pointer = -1;
        for(Tiles tile1: player.TilesInHand){
            pointer++;
            if(tile1.isSame(tile)){
                tile1.setInHand(false);
                player.TilesInHand.get(pointer+1).setInHand(false);
                player.TilesInHand.get(pointer+2).setInHand(false);
                player.TilesInHand.get(pointer+3).setInHand(false);
                player.GangTiles.add(tile1);
                player.GangTiles.add(player.TilesInHand.get(pointer+1));
                player.GangTiles.add(player.TilesInHand.get(pointer+2));
                player.GangTiles.add(player.TilesInHand.get(pointer+3));
                player.three++;
                break;
            }
        }
        return null;
    }

    @Test
    public void test(){
        ArrayList<Tiles> list = new ArrayList<>();
        Tiles t1 = new Tiles("Wan",1);
        Tiles t2 = new Tiles("Wan",1);
        Tiles t3 = new Tiles("Wan",1);
        Tiles t5 = new Tiles("Wan",2);
        Tiles t6 = new Tiles("Wan",2);
        Tiles t7 = new Tiles("Wan",2);
        list.add(t1);
        list.add(t2);
        list.add(t3);
        list.add(t5);
        list.add(t6);
        list.add(t7);
        Player player = new Player("player1",list);

        for(Tiles t:list){
            t.setInHand(true);
            t.setUsed(false);
        }

        //AnGang(player);
        System.out.println(checkPeng(player,t1));
        System.out.println(checkPeng(player,t5));
        System.out.println(checkMingGang(player,t5));
        Peng(player,t5);
        MingGang(player,t1);
        for(Tiles tt:list){
            System.out.println(tt.getNumber()+tt.getType()+tt.getInHand()+tt.getUsed());
        }
    }
}
