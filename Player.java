package GameLogic;


import java.util.ArrayList;

public class Player {
    public Game.GameClient gameClient;
    public ArrayList<Tiles> PengTiles;
    public ArrayList<Tiles> GangTiles;
    public String name;
    public ArrayList<Tiles> TilesInHand;
    public boolean turn;
    public boolean peng;
    public boolean gang;
    public boolean win;
    public int two = 0;
    public int three = 0;

    public Player() {

    }

    public Player(String name, ArrayList<Tiles> TilesInHand) {
        this.name = name;
        this.TilesInHand = TilesInHand;
        PengTiles = new ArrayList<>();
        GangTiles = new ArrayList<>();
    }

    public ArrayList<Tiles> getTilesInHand() {
        return TilesInHand;
    }

    public ArrayList<Tiles> getPengTiles() {
        return PengTiles;
    }

    public ArrayList<Tiles> getGangTiles() {
        return GangTiles;
    }


    public String getHostName() {
        return gameClient.getIpPort();
    }

    public void setGang(boolean gang) {
        this.gang = gang;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPeng(boolean peng) {
        this.peng = peng;
    }

    public void setTurn(boolean turn) {
        this.turn = turn;
    }

    public void setWin(boolean win) {
        this.win = win;
    }

    public String getName() {
        return name;
    }

    public boolean getGang() {
        return gang;
    }

    public boolean getPeng() {
        return peng;
    }

    public boolean getTurn() {
        return turn;
    }

    public boolean getWin() {
        return win;
    }

    public int getTwo() {
        return two;
    }

    public int getThree() {
        return three;
    }

    public static Player nextPlayer(ArrayList<Player> list) {
        int pointer = -1;
        for (Player player : list) {
            pointer++;
            if (player.getTurn()) {
                player.setTurn(false);
                try {
                    list.get(pointer + 1).setTurn(true);
                    return list.get(pointer + 1);
                } catch (Exception e) {
                    list.get(0).setTurn(true);
                    return list.get(0);
                }
            }
        }
        return null;
    }

    public static Player curPlayer(ArrayList<Player> list) {
        for (Player player : list) {
            if (player.getTurn()) {
                return player;
            }
        }
        return null;
    }

    public static int findPlayer(ArrayList<Player> b, String a) {
        for (int i = 0; i < b.size(); i++) {
            if (b.get(i).getName().equals(a)) {
                return i;
            }
        }
        return -1;
    }

    public void test() {

        ArrayList<Player> players = new ArrayList<>();
        ArrayList<Tiles> TilesInHand1 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand2 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand3 = new ArrayList<>();
        ArrayList<Tiles> TilesInHand4 = new ArrayList<>();
        Player player1 = new Player("Player1", TilesInHand1);
        player1.setTurn(true);
        Player player2 = new Player("Player2", TilesInHand2);
        Player player3 = new Player("Player3", TilesInHand3);
        Player player4 = new Player("Player4", TilesInHand4);
        players.add(player1);
        players.add(player2);
        players.add(player3);
        players.add(player4);


        System.out.println(curPlayer(players));
        nextPlayer(players);
        System.out.println(curPlayer(players));
        nextPlayer(players);
        System.out.println(curPlayer(players));
        nextPlayer(players);
        System.out.println(curPlayer(players));
        nextPlayer(players);
        System.out.println(curPlayer(players));
    }

    @Override
    public String toString() {
        return "Player{" +
                "hostName='" + gameClient.getIpPort() + '\'' +
                ", PengTiles=" + PengTiles +
                ", GangTiles=" + GangTiles +
                ", name='" + name + '\'' +
                ", TilesInHand=" + TilesInHand +
                ", turn=" + turn +
                ", peng=" + peng +
                ", gang=" + gang +
                ", win=" + win +
                ", two=" + two +
                ", three=" + three +
                '}';
    }
}
