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

    public void Peng(Player player, Tiles tile){
        player.TilesInHand.add(tile);
        player.TilesInHand = Tiles_management.NeatenTile(player.TilesInHand);
        int pointer = -1;
        for(Tiles tile1: player.TilesInHand){
            pointer++;
            if(tile1.isSame(tile)){
                tile1.setInHand(false);
                player.TilesInHand.get(pointer+1).setInHand(false);
                player.TilesInHand.get(pointer+2).setInHand(false);
                player.three++;
                break;
            }
        }
    }

    public void MingGang(Player player, Tiles tile){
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
                player.three++;
                break;
            }
        }

    }

    public static void AnGang(Player player){
        ArrayList<Tiles> Gang = new ArrayList<>();
        for(int i = 0;i<player.TilesInHand.size();i++){
            if(checkUnUsedNumber(player.TilesInHand,player.TilesInHand.get(i)) == 4){
                Gang.add(player.TilesInHand.get(i));
                i = i + 3;
            }
        }
        System.out.println("Here is the tile you can AnGang: ");
        for(Tiles tiles2: Gang){
            System.out.print(tiles2.getNumber()+tiles2.getType()+"  ");
        }
        System.out.println();
        System.out.println("Please enter the tile you want to AnGang: ");
        Scanner scanner = new Scanner(System.in);
        String t = scanner.next();

        boolean find = false;
        for(Tiles tiles3:Gang){
            if((tiles3.getNumber()+tiles3.getType()).equals(t)){
                int pointer2 = -1;
                for(Tiles tiles4: player.TilesInHand){
                    pointer2++;
                    if(tiles3.isSame(tiles4)){
                        tiles3.setInHand(false);
                        player.TilesInHand.get(pointer2+1).setInHand(false);
                        player.TilesInHand.get(pointer2+2).setInHand(false);
                        player.TilesInHand.get(pointer2+3).setInHand(false);
                        player.three++;
                        break;
                    }
                }
                find = true;
                break;
            }
        }
        if(!find){
            System.out.println("Sorry, you enter the wrong tile, please try it again.");
            AnGang(player);
        }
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
