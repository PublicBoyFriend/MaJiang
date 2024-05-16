package GameLogic;

import org.junit.Test;

import java.util.ArrayList;

public class Hu {
    public static int checkUnUsedNumber(ArrayList<Tiles> list, Tiles tile){
        int number = 0;
        for(Tiles tile1:list){
            if(tile1.isSame(tile) & !tile1.getUsed() & tile1.getInHand()){
                number++;
            }
        }
        return number;
    }
    public static Tiles findNextDifferent(Tiles tile, ArrayList<Tiles> list){
        int pointer = -1;
        for(Tiles tiles:list){
            pointer++;
            if(tiles.isSame(tile) & tiles.getInHand()){
                while(pointer < list.size()){
                    if(pointer+1 == list.size()){
                        return null;
                    }
                    if(!tile.isSame(list.get(pointer+1)) & !list.get(pointer+1).getUsed() & list.get(pointer+1).getInHand()){
                        return list.get(pointer+1);
                    }
                    pointer++;
                }
            }
        }
        return null;
    }
    public static boolean checkThree(Player player){//only check the tiles in hand
        int pointer = -1;
        for(Tiles tile: player.TilesInHand){
            pointer++;
            if(!tile.getUsed() & tile.getInHand()){
                if(tile.getNumber() != -1) {//address the tile contains number
                    if (checkUnUsedNumber(player.TilesInHand, tile) > 2) {
                        if (tile.getInHand() & player.TilesInHand.get(pointer + 1).getInHand() & player.TilesInHand.get(pointer + 2).getInHand()) {
                            tile.setUsed(true);
                            player.TilesInHand.get(pointer + 1).setUsed(true);
                            player.TilesInHand.get(pointer + 2).setUsed(true);
                            player.three++;
                        }
                    } else {
                        if (findNextDifferent(tile, player.TilesInHand) != null && findNextDifferent(findNextDifferent(tile, player.TilesInHand), player.TilesInHand) != null) {
                            if (tile.getInHand() & findNextDifferent(tile, player.TilesInHand).getInHand() & findNextDifferent(findNextDifferent(tile, player.TilesInHand), player.TilesInHand).getInHand()) {
                                Tiles tile2 = findNextDifferent(tile, player.TilesInHand);
                                Tiles tile3 = findNextDifferent(tile2, player.TilesInHand);
                                if (tile2.getNumber() == tile.getNumber() + 1 & tile3.getNumber() == tile2.getNumber() + 1 & tile3.getType().equals(tile.getType()) & tile2.getType().equals(tile.getType())) {
                                    tile.setUsed(true);
                                    tile2.setUsed(true);
                                    tile3.setUsed(true);
                                    player.three++;
                                }
                            }
                        }
                    }
                }else{//address the tiles do not contain number
                    if(checkUnUsedNumber(player.TilesInHand, tile) > 2){
                        if(tile.getInHand() & player.TilesInHand.get(pointer + 1).getInHand() & player.TilesInHand.get(pointer + 2).getInHand() ) {
                            tile.setUsed(true);
                            player.TilesInHand.get(pointer + 1).setUsed(true);
                            player.TilesInHand.get(pointer + 2).setUsed(true);
                            player.three++;
                        }
                    }
                }
            }
        }
        for(Tiles tiles:player.TilesInHand){
            if(!tiles.getUsed()){
                for(Tiles tiles1:player.TilesInHand){
                    tiles1.setUsed(false);
                }
                player.three = 0;
                return false;
            }
        }
        return true;
    }
    public static boolean checkHu(Player player){

        int pointer = -1;

        for(Tiles tiles1: player.TilesInHand){
            pointer++;
            if(checkUnUsedNumber(player.TilesInHand,tiles1) >= 2){
                tiles1.setUsed(true);
                player.TilesInHand.get(pointer+1).setUsed(true);
                player.two++;
                checkThree(player);

                if(player.getThree() == 4 && player.getTwo() == 1){
                    for(Tiles tiles: player.TilesInHand){
                        tiles.setUsed(false);
                    }
                    player.three = 0;
                    player.two = 0;
                    return true;
                }
                else{
                    for(Tiles tiles: player.TilesInHand){
                        tiles.setUsed(false);
                    }
                    player.three = 0;
                    player.two = 0;
                }
            }
        }
    return false;
    }

    @Test
    public void test1(){
        ArrayList<Tiles> list = new ArrayList<>();
        Tiles t1 = new Tiles("Wan",1);
        Tiles t2 = new Tiles("Wan",2);
        Tiles t3 = new Tiles("Wan",2);
        Tiles t4 = new Tiles("Wan",3);
        Tiles t5 = new Tiles("Wan",3);
        Tiles t6 = new Tiles("Wan",4);
        Tiles t7 = new Tiles("Wan",5);
        Tiles t8 = new Tiles("Wan",5);
        Tiles t9 = new Tiles("Wan",5);
        Tiles t10 = new Tiles("Dong",-1);
        Tiles t11 = new Tiles("Dong",-1);
        Tiles t12 = new Tiles("Dong",-1);
        Tiles t13 = new Tiles("Xi",-1);
        Tiles t14 = new Tiles("Xi",-1);

        list.add(t1);
        list.add(t2);
        list.add(t3);
        list.add(t4);
        list.add(t5);
        list.add(t6);
        list.add(t7);
        list.add(t8);
        list.add(t9);
        list.add(t10);
        list.add(t11);
        list.add(t12);
        list.add(t13);
        list.add(t14);

        for(Tiles t:list){
            t.setInHand(true);
        }

        Player player = new Player("player1",list);
        System.out.println(checkUnUsedNumber(list,t7));
        System.out.println(checkHu(player));
    }
}
