package GameInterface;

import GameLogic.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class UI extends Application {
    public Player player;
    public static Game game = new Game();
    public boolean isPressed;
    public static PrintWriter out = null;
    public static boolean start;
    public static ConcurrentLinkedQueue<String> messageQueue = new ConcurrentLinkedQueue<>();
    public static Socket echoSocket;
    private AtomicInteger selectedTileIndex;

    public static void main(String[] args) {
        Start_Game();
    }

    public static void Start_Game() {
        launch();
    }

    private static String readMessage() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(echoSocket.getInputStream()));
            out = new PrintWriter(echoSocket.getOutputStream(), true);
            String response;
            if ((response = in.readLine()) != null) {
                return response; // Adds the received message to the client's messageQueue
            }
        } catch (IOException e) {
            System.out.println("Error reading from server: " + e.getMessage());
        }
        return null;
    }

    // Method to send messages to the server
    public static void sendMessage(String msg) {
        if (out != null) {
            out.println(msg); // Send message to server
            System.out.println("Message sent to server: " + msg);
        } else {
            System.out.println("Connection is not established.");
        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        echoSocket = new Socket("10.19.43.138", 10007);

        game.player1 = new Player("Player1", new ArrayList<>());
        game.player2 = new Player("Player2", new ArrayList<>());
        game.player3 = new Player("Player3", new ArrayList<>());
        game.player4 = new Player("Player4", new ArrayList<>());

        game.players.add(game.player1);
        game.players.add(game.player2);
        game.players.add(game.player3);
        game.players.add(game.player4);

        String playName = readMessage();
        System.out.println("This player is：" + playName);

        for (Player item : game.players) {
            if (playName.equals(item.getName())) {
                player = item;
            }
        }

        System.out.println("playerName done");
        // receive tile
        for (int i = 0; i < 13; i++) {
            String m = readMessage();
            System.out.println(m);
            int n = Integer.parseInt(m.substring(9, 10));
            String t = m.substring(10);
            Tiles tile = new Tiles(t, n);
            player.TilesInHand.add(tile);
            tile.setInHand(true);
        }

        for (Player player : game.players) {
            Tiles_management.NeatenTile(player.TilesInHand);
        }

        Image backgroundImage = new Image(getClass().getResource("/GameInterface/Image/background.png").toExternalForm());
        BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, true, false);
        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize);

        AnchorPane gameElements = new AnchorPane();
        gameElements.setBackground(new Background(background));
        Scene gameScene = new Scene(gameElements, 1200, 800);
        stage.setScene(gameScene);//open menu

        TilesInHand.showThrow(gameElements, game.DroppedTiles, 20, 50);

        TilesInHand.Show_Others(gameElements, player, game.players);

        TilesInHand.showDropped(gameElements, Game.droppedTile);//展示扔的

        System.out.println(player.getTilesInHand().size());
        selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand());
        TilesInHand.showPG(gameElements, game.players, 1030, 20);
        // set the thing need to be shown
        stage.setScene(gameScene);
        stage.show();

        Thread thread = new Thread(() -> {
            while (!game.isOver) {
                String message = readMessage();
                String p = message.substring(0, 7);
                String action = message.substring(7, 9);
                int n = Integer.parseInt(message.substring(9, 10));
                String t = message.substring(10);
                Tiles tile = new Tiles(t, n);
                //test
                if (action.equals("fa")) {
                    if (p.equals(player.getName())) {
                        player.TilesInHand.add(tile); // add tile in your hand
                        tile.setInHand(true);
                        thMethod(gameElements);
                        checkGangAndHu(tile, gameElements);
                    }

                } else if (action.equals("th")) {
                    String message2 = message;
                    String p2 = message2.substring(0, 7);
                    int n2 = Integer.parseInt(message2.substring(9, 10));
                    String t2 = message2.substring(10);
                    Tiles tile2 = new Tiles(t2, n2);
                    Game.droppedTile = tile2;
                    Platform.runLater(() -> {
                        TilesInHand.showDropped(gameElements, Game.droppedTile);
                    });
                    if (!p2.equals(player.getName())) {
                        System.out.println("NOT YOU");
                        boolean actionTaken = false;
                        if (Hu.checkOtherHu(player, tile2) || PengGang.checkMingGang(player, tile2) || PengGang.checkPeng(player, tile2)) {
                            if (Hu.checkOtherHu(player, tile2)) {
                                System.out.println("hu");
                                Button huButton = new Button("Hu");
                                huButton.setLayoutX(700);
                                huButton.setLayoutY(600);
                                huButton.setOnAction(actionEvent -> {
                                    sendMessage(player.getName() + "hu" + tile2.getNumber() + tile2.getType());
                                    game.isOver = true;
                                    isPressed = true;
                                    Platform.runLater(() -> gameElements.getChildren().remove(huButton));
                                    // update
                                    Platform.runLater(() -> selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand()));
                                });
                                Platform.runLater(() -> gameElements.getChildren().add(huButton));
                                actionTaken = true;
                            }
                            if (PengGang.checkMingGang(player, tile2)) {
                                System.out.println("Gang");
                                Button mingGangButton = new Button("Gang");
                                mingGangButton.setLayoutX(600);
                                mingGangButton.setLayoutY(600);
                                mingGangButton.setOnAction(actionEvent -> {
                                    sendMessage(player.getName() + "mi" + tile2.getNumber() + tile2.getType());
                                    PengGang.MingGang(player, tile2);
                                    isPressed = true;
                                    Platform.runLater(() -> gameElements.getChildren().remove(mingGangButton));
                                    // update
                                    Platform.runLater(() -> selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand()));
                                });
                                Platform.runLater(() -> gameElements.getChildren().add(mingGangButton));
                                actionTaken = true;
                            }
                            if (PengGang.checkPeng(player, tile2)) {
                                System.out.println("Peng");
                                Button pengButton = new Button("Peng");
                                pengButton.setLayoutX(800);
                                pengButton.setLayoutY(600);
                                pengButton.setOnAction(actionEvent -> {
                                    sendMessage(player.getName() + "pe" + tile2.getNumber() + tile2.getType());
                                    PengGang.Peng(player, tile2);
                                    Platform.runLater(() -> gameElements.getChildren().remove(pengButton));
                                    // update
                                    Platform.runLater(() -> selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand()));
                                    // keep throwing
                                    thMethod(gameElements);
                                });
                                Platform.runLater(() -> gameElements.getChildren().add(pengButton));
                                actionTaken = true;
                            }
                            if (actionTaken) {
                                Button passButton = new Button("Pass");
                                passButton.setLayoutX(900);
                                passButton.setLayoutY(600);
                                passButton.setOnAction(actionEvent -> {
                                    sendMessage(player.getName() + "pa" + tile2.getNumber() + tile2.getType());
                                    game.DroppedTiles.add(tile2);
                                    Platform.runLater(() -> gameElements.getChildren().remove(passButton));
                                });
                                Platform.runLater(() -> gameElements.getChildren().add(passButton));
                            }
                        } else {
                            sendMessage(player.getName() + "pa" + tile2.getNumber() + tile2.getType());
                        }
                    }
                } else if (action.equals("hu")) {
                    game.isOver = true;
                    gameElements.getChildren().clear();
                    Label e = new Label(" Player1 Win！！！");
                    e.setStyle("-fx-background-color: transparent;-fx-text-fill: red;-fx-font-weight: bold;-fx-font-size: 20px;");
                    e.setLayoutX(600);
                    e.setLayoutY(400);
                    gameElements.getChildren().add(e);
                    break;
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    private void thMethod(AnchorPane gameElements) {
        Tiles_management.NeatenTile(player.TilesInHand);
        Platform.runLater(() -> {
            gameElements.getChildren().clear();
            selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand());
        });
        // Always create and show the "Throw" button
        System.out.println("throw");
        Button throwButton = new Button("Throw Tile"); // button to throw a tile
        throwButton.setLayoutX(800);
        throwButton.setLayoutY(600);
        throwButton.setOnAction(e -> {
            Tiles selectedTile = player.getTilesInHand().get(selectedTileIndex.get());
            System.out.println(selectedTileIndex + ":" + selectedTile.getNumber() + "-" + selectedTile.getType());
            sendMessage(player.getName() + "th" + selectedTile.getNumber() + selectedTile.getType());
            Game.droppedTile = selectedTile;
            Platform.runLater(() -> {
                gameElements.getChildren().clear();
                selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand());
                TilesInHand.showDropped(gameElements, Game.droppedTile);
            });
            player.TilesInHand.remove(selectedTileIndex.get());
        });
        Platform.runLater(() -> gameElements.getChildren().add(throwButton));
    }

    private void checkGangAndHu(Tiles tile, AnchorPane gameElements) {
        if (Hu.checkSelfHu(player)) {
            System.out.println("hu");
            Button huButton = new Button("Hu");
            huButton.setLayoutX(700);
            huButton.setLayoutY(600);
            huButton.setOnAction(actionEvent -> {
                sendMessage(player.getName() + "hu" + tile.getNumber() + tile.getType());
                game.isOver = true;
                isPressed = true;
            });
            Platform.runLater(() -> gameElements.getChildren().add(huButton));
        } else if (PengGang.checkAnGang(player) > 0) { // check AnGang
            System.out.println("gang");
            Button anGangButton = new Button("Gang");
            anGangButton.setLayoutX(600);
            anGangButton.setLayoutY(600);
            anGangButton.setOnAction(actionEvent -> {
                selectedTileIndex = TilesInHand.Show_TilesInHand(gameElements, player.getTilesInHand());
                Tiles selectedTile = player.getTilesInHand().get(selectedTileIndex.get());
                PengGang.AnGang(player, selectedTile);
                sendMessage(player.getName() + "an" + selectedTile.getNumber() + selectedTile.getType());
                isPressed = true;
            });
            Platform.runLater(() -> gameElements.getChildren().add(anGangButton));
        }
    }

    @Override
    public void init() throws Exception {
        super.init();
    }

    @Override
    public void stop() throws Exception {
        super.stop();
    }
}
