package GameLogic;

import java.util.ArrayList;
import org.junit.*;
import static org.junit.Assert.*;

public class Tiles {
    public String type;//includes Wan Tong Tiao Dong Xi Nan Bei Zhong Fa Bai
    public int number;//the number from 1 to 9
    public boolean used = false;//this attribute is used in judging Hu
    public boolean inHand = false;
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

    public boolean getUsed(){
        return used;
    }

    public boolean getInHand(){return inHand;}

    public void setInHand(Boolean a){
        this.inHand = a;
    }

    public void setUsed(Boolean a){
        this.used = a;
    }

    public boolean isSame(Tiles a){
        if(a.getType().equals(type) & a.getNumber() == number){
            return true;
        }else{
            return false;
        }
    }

    @Test
    public void test(){
        Tiles t1 = new Tiles("Wan",1);
        Tiles t2 = new Tiles("Wan",2);
        Tiles t3 = new Tiles("Wan",1);
        System.out.println(t1.isSame(t2));
        System.out.println(t1.isSame(t3));
    }


}
