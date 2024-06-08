
package GameLogic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;


public class Game {
    public ArrayList<Tiles> DroppedTiles = new ArrayList<>();
    public ArrayList<Tiles> RemainingTiles = new ArrayList<>();

    public Player player1 = new Player("Player1", new ArrayList<>());
    public Player player2 = new Player("Player2", new ArrayList<>());
    public Player player3 = new Player("Player3", new ArrayList<>());
    public Player player4 = new Player("Player4", new ArrayList<>());
    public ArrayList<Player> players;
    public static Player currentPlay;
    public static Tiles droppedTile;
    public boolean isOver;

    public static ConcurrentLinkedQueue<String> messageQueue = new ConcurrentLinkedQueue<>();

    public Game() {
        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
        players.add(player3);
        players.add(player4);
    }

    public static class GameClient {

        private Socket socket;

        private String ipPort;

        private PrintWriter out;
        private BufferedReader in;

        public String getIpPort() {
            return ipPort;
        }

        public GameClient(Socket socket) throws IOException {
            this.socket = socket;
            this.ipPort = socket.getInetAddress().getHostAddress() + ":" + socket.getPort();
            this.out = new PrintWriter(socket.getOutputStream(), true);
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        }

        public void sendMessage(String message) {
            out.println(message);
        }

        public String readMessage() throws IOException {
            return in.readLine();
        }
    }

    public static class EchoServer {
        protected static volatile boolean serverContinue = true;
        public static final AtomicInteger clientCount = new AtomicInteger(0);
        public static final Set<String> clientIpPorts = ConcurrentHashMap.newKeySet();
        public static Map<Socket, PrintWriter> clientWriters = new ConcurrentHashMap<>();
        public static final List<GameClient> GAME_CLIENTS = new ArrayList<>();

        public static synchronized void addClientIP(String clientIP) {
            clientIpPorts.add(clientIP);
        }

        public static synchronized void removeClientIP(String clientIP) {
            clientIpPorts.remove(clientIP);
        }

        public static synchronized Set<String> getClientIpPorts() {
            return new HashSet<>(clientIpPorts);
        }

        public static void startConnection() {
            int portNumber = 10007;

            new Thread(() -> {
                try (ServerSocket serverSocket = new ServerSocket(portNumber)) {
                    System.out.println("Server is running on port " + portNumber);
                    while (serverContinue) {
                        try {
                            Socket clientSocket = serverSocket.accept();
                            GAME_CLIENTS.add(new GameClient(clientSocket));
                            clientCount.incrementAndGet();
                            // new Thread(new ClientHandler(clientSocket)).start();
                        } catch (IOException e) {
                            System.out.println("Exception caught when trying to listen on port "
                                    + portNumber + " or listening for a connection");
                            System.out.println(e.getMessage());
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Could not listen on port " + portNumber);
                    System.out.println(e.getMessage());
                }
            }).start();
        }


        public static class ClientHandler extends Thread {
            private Socket clientSocket;

            public ClientHandler(Socket socket) {
                this.clientSocket = socket;
            }

            public void run() {
                try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                    String clientIP = clientSocket.getInetAddress().getHostAddress();
                    addClientIP(clientIP + ":" + clientSocket.getPort());
                    clientWriters.put(clientSocket, out);
                    System.out.println("Client " + clientIP + " connected");

                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        messageQueue.add(inputLine);
                        System.out.println(messageQueue);
                        System.out.println("102");
                        //out.println(inputLine);
                        sendMessage(inputLine);
                    }
                } catch (IOException e) {
                    System.err.println("Connection reset: " + e.getMessage());
                } finally {
                    try {
                        String clientIP = clientSocket.getInetAddress().getHostAddress();
                        removeClientIP(clientIP);
                        clientWriters.remove(clientSocket);
                        clientSocket.close();
                        System.out.println("Client " + clientIP + " disconnected");
                    } catch (IOException e) {
                        System.err.println("Error closing client socket: " + e.getMessage());
                    }
                }
            }
        }

        public static void sendMessage(String message) {
            for (Map.Entry<Socket, PrintWriter> entry : clientWriters.entrySet()) {
                entry.getValue().println(message);
            }
        }
    }

    public static Game Initialize() throws InterruptedException {
        Game game = new Game();
        game.isOver = false;
        Tiles_management.createTiles(game.RemainingTiles);  // Initialize tiles

        // Client List
        System.out.println(EchoServer.GAME_CLIENTS.size());

        if (EchoServer.GAME_CLIENTS.size() < 4) {  // Ensure sufficient player connections
            System.out.println("Waiting for more connections to start the game.");
        }
        for (int i = 0; i < game.players.size(); i++) {
            // Get player information
            Player player = game.players.get(i);
            // Dealing cards
            Tiles_management.HandOutTiles(player, game.RemainingTiles);
            player.gameClient = EchoServer.GAME_CLIENTS.get(i);
            // Send player name to client
            player.gameClient.sendMessage(player.getName());
        }

        // Set initial player
        currentPlay = game.player1;
        currentPlay.setTurn(true);

        return game;
    }


    public static void main(String args[]) throws InterruptedException, IOException {
        EchoServer.startConnection();
        System.out.println("Server started, waiting for player link");
        while (EchoServer.clientCount.get() < 4) {
            // Loop waiting for client link.
            Thread.sleep(1000);
        }
        System.out.println("The number of players has been met, starting the game......");
        // main program
        // Initial game
        Game game = Game.Initialize();
        currentPlay = Player.curPlayer(game.players);

        // Execute the licensing logic.
        for (Player player : game.players) {
            for (int i = 0; i < 13; i++) {
                Tiles tile = player.TilesInHand.get(i);
                String message = player.getName() + "fa" + tile.getNumber() + tile.getType();
                player.gameClient.sendMessage(message);
                Thread.sleep(10);
            }
        }
        boolean checkCatch = true;//Determine whether to draw cards in each round
        // Starting from the fourteenth card, turn
        while (!game.RemainingTiles.isEmpty() && !game.isOver) {
            if (checkCatch) {
                Tiles catchTile = Tiles_management.HandOutTile(currentPlay, game.RemainingTiles);
                catchTile.inHand = true;
                String message = currentPlay.getName() + "fa" + catchTile.number + catchTile.type;
                System.out.println(message);
                // License transmission information
                currentPlay.gameClient.sendMessage(message);
            }
            String message = currentPlay.gameClient.readMessage();
            System.out.println(message);
            // Waiting for the player's actions to be dealt in the current turn
            String action = message.substring(7, 9);
            int n = Integer.parseInt(message.substring(9, 10));
            String t = message.substring(10);
            Tiles tile = new Tiles(t, n);

            //Make corresponding actions
            //Three situations:
            if (action.equals("hu")) {
                System.out.println(currentPlay.getName() + message);
                //Self drawn Hu: Change the game end judgment value to true, pass on the game end and winner information to everyone, and end the current loop
                game.isOver = true;
                EchoServer.sendMessage(currentPlay.getName() + message);
                break;
            } else if (action.equals("an")) {
                //Dark Bars: Changes the player's hand and the number of tiles they have crossed, transmitting information about the changes in tiles they have crossed to everyone.
                //The current player remains unchanged and starts the turn again (loop)
                PengGang.MingGang(currentPlay, tile);
                EchoServer.sendMessage(message);//Transferring changes to other people's display of bars in the deck.
                System.out.println(currentPlay.getName() + message);
                checkCatch = true;
                continue;
            } else if (action.equals("th")) {
                //Throw Card: Throw the player's selected hand card out, pass the card information to everyone, and continue the current loop.
                currentPlay.TilesInHand.remove(tile);
                tile.inHand = false;
                game.DroppedTiles.add(tile);
            }

            //If a single loop reaches this point, it indicates that the operation is throwing cards
            //So if the last card is dealt in this round, it means that the current player is unable to make a move
            //And they can directly judge the end of the turn and not proceed with any subsequent operations
            //At the end of the game, return the end message to all players.
            if (game.RemainingTiles.isEmpty()) {
                game.isOver = true;
                break;
            }
            for (Player player : game.next3Plays()) {
                player.gameClient.sendMessage(message);
                System.out.println("send" + message);
                String readMessage = player.gameClient.readMessage();
                System.out.println("reply" + readMessage);
                //Hu>Gang/Peng>Pass
                Tiles tile_get = new Tiles(readMessage.substring(10), Integer.parseInt(readMessage.substring(9, 10)));
                String action_get = readMessage.substring(7, 9);
                if (action_get.equals("hu")) {
                    //Hu: Similar to self drawn Hu
                    //(changing the game end judgment value to true, passing the game end and winner information to everyone, and ending the current loop)
                    game.isOver = true;
                    EchoServer.sendMessage(player.getName() + readMessage);
                    break;
                } else if (action_get.equals("mi")) {
                    //Mingbang:Changes the current player's number of strokes, hand, and display card variables.
                    //And transmits information about the changes in display cards to everyone.
                    //In the current turn, the player who changes to a bar starts the loop again
                    for (Player item : game.players) {
                        if (item.getName().equals(player.getName())) {
                            PengGang.MingGang(item, tile_get);
                            currentPlay.turn = false;
                            item.turn = true;
                            currentPlay = item;
                        }
                    }
                    EchoServer.sendMessage(readMessage);
                    checkCatch = true;
                    break;
                } else if (action_get.equals("pe")) {
                    //Peng: Change the current player's number of strokes, hand, and display card variables, and transmit the change information of display cards to everyone.
                    //In the current turn, the player changes to a Peng player, does not touch cards, and starts the loop again
                    for (Player item : game.players) {
                        if (item.getName().equals(readMessage.substring(0, 7))) {
                            PengGang.Peng(item, tile_get);
                            currentPlay.turn = false;
                            item.turn = true;
                            currentPlay = item;
                        }
                    }
                    EchoServer.sendMessage(readMessage);
                    checkCatch = false;
                    //wait
                    break;
                } else if (action_get.equals("pa")) {
                    //Passed without any operation
                    checkCatch = true;
                    currentPlay = Player.nextPlayer(game.players);
                }

            }
            System.out.println("Go to the next round");
        }
    }

    private Player[] next3Plays() {
        if (currentPlay.equals(player1)) {
            return new Player[]{player2, player3, player4};
        }
        if (currentPlay.equals(player2)) {
            return new Player[]{player3, player4, player1};
        }
        if (currentPlay.equals(player3)) {
            return new Player[]{player4, player1, player2};
        }
        if (currentPlay.equals(player4)) {
            return new Player[]{player1, player2, player3};
        }
        return new Player[]{player1, player2, player3};
    }
}

