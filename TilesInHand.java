package GameInterface;

import GameLogic.Player;
import GameLogic.Tiles;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class TilesInHand {

    public static void Show_Others(AnchorPane plane, Player I, ArrayList<Player> players) {
        int position1 = Integer.parseInt(I.name.substring(6));
        for (Player playerO : players) {
            if (playerO != I) { // make sure it isn't you
                int position2 = Integer.parseInt(playerO.name.substring(6)) % 4;
                int tileCount = playerO.getTilesInHand().size();

                if ((position1 + 1) % 4 == position2) {
                    show_right(plane, tileCount);
                } else if ((position1 + 2) % 4 == position2) {
                    show_opposite(plane, tileCount);
                } else if ((position1 + 3) % 4 == position2) {
                    show_left(plane, tileCount);
                }
            }
        }
    }

    public static void show_left(AnchorPane plane, int tileCount) {
        for (int i = 0; i < tileCount; i++) {
            ImageView imageView = new ImageView(new Image("file:src/GameInterface/Image/left.png"));
            imageView.setFitWidth(20);  // set width
            imageView.setFitHeight(20);  // set height
            imageView.setX(250);  // X is ensured
            imageView.setY(300 + i * 25);  // Arrange them lengthwise, leaving a little space between each card
            plane.getChildren().add(imageView);
        }
    }

    public static void show_right(AnchorPane plane, int tileCount) {
        for (int i = 0; i < tileCount; i++) {
            ImageView imageView = new ImageView(new Image("file:src/GameInterface/Image/right.png"));
            imageView.setFitWidth(20);  // set width
            imageView.setFitHeight(20);  // set height
            imageView.setX(950);  // it could adjust the real location you need
            imageView.setY(300 + i * 25);  // Arrange them lengthwise, leaving a little space between each card
            plane.getChildren().add(imageView);
        }
    }

    public static void show_opposite(AnchorPane plane, int tileCount) {
        for (int i = 0; i < tileCount; i++) {
            ImageView imageView = new ImageView(new Image("file:src/GameInterface/Image/opposite.png"));
            imageView.setFitWidth(20);  // set width
            imageView.setFitHeight(20);  // set height
            imageView.setX(400 + i * 25);  // Arrange them lengthwise, leaving a little space between each card
            imageView.setY(50);  // Y is ensured
            plane.getChildren().add(imageView);
        }
    }

    public static void showThrow(AnchorPane plane, ArrayList<Tiles> tiles, int startX, int startY) {
        int tilesPerRow = 5;
        int tileWidth = 25;
        int tileHeight = 30;
        int spacing = 5;

        for (int i = 0; i < tiles.size(); i++) {
            int row = i / tilesPerRow;
            int col = i % tilesPerRow;

            ImageView imageView = returnPic(tiles.get(i));
            imageView.setFitWidth(tileWidth);
            imageView.setFitHeight(tileHeight);
            imageView.setX(startX + col * (tileWidth + spacing));
            imageView.setY(startY + row * (tileHeight + spacing));

            plane.getChildren().add(imageView);
        }
    }

    public static void showDropped(AnchorPane plane, Tiles tile) {
        if (tile != null) {
            // Assuming a method returnPic that converts a tile to an ImageView
            ImageView imageView = returnPic(tile);
            if (imageView != null) {
                // Set dimensions for the tile image
                int tileWidth = 40;  // Width of the tile image
                int tileHeight = 60; // Height of the tile image

                // Set the tile image to fit the predefined dimensions
                imageView.setFitWidth(tileWidth);
                imageView.setFitHeight(tileHeight);

                // Calculate the center position for the tile
                // This assumes the plane's width and height can be accessed or are known.
                // Adjust the position such that the image is centered on the pane.
                double centerX = 600;
                double centerY = 400;

                // Set the position of the ImageView
                imageView.setLayoutX(centerX);
                imageView.setLayoutY(centerY);

                // Add the ImageView to the plane
                plane.getChildren().add(imageView);
            } else {
                System.out.println("Tile image could not be loaded.");
            }
        }
    }


    public static void showPG(AnchorPane plane, ArrayList<Player> players, int X, int baseY) {
        int tileWidth = 20; // Width of each tile
        int tileHeight = 35; // Height of each tile
        int spacingX = 5; // Horizontal spacing between tiles
        int spacingY = 10; // Vertical spacing between rows of tiles
        int tilesPerRow = 4; // Number of tiles per row
        int playerSpacingY = 200; // Vertical spacing between each player's display area

        for (int j = 0; j < players.size(); j++) {
            Player player = players.get(j);
            ArrayList<Tiles> pengTiles = player.getPengTiles(); // Assuming there's a getPengTiles method
            ArrayList<Tiles> gangTiles = player.getGangTiles(); // Assuming there's a getGangTiles method
            int playerBaseY = baseY + j * playerSpacingY; // Starting Y position for each player's tiles

            // Display player's name
            Label playerNameLabel = new Label(player.getName());
            playerNameLabel.setLayoutX(X);
            playerNameLabel.setLayoutY(playerBaseY);
            plane.getChildren().add(playerNameLabel);

            int tilesStartY = playerBaseY + 30; // Start Y position for tiles, slightly below the name label

            // Display Peng tiles
            tilesStartY = displayPlayerTiles(plane, pengTiles, X, tilesStartY, tileWidth, tileHeight, spacingX, spacingY, tilesPerRow);

            // Display Gang tiles
            displayPlayerTiles(plane, gangTiles, X, tilesStartY, tileWidth, tileHeight, spacingX, spacingY, tilesPerRow);
        }
    }

    private static int displayPlayerTiles(AnchorPane plane, ArrayList<Tiles> tiles, int X, int startY, int tileWidth, int tileHeight, int spacingX, int spacingY, int tilesPerRow) {
        for (int i = 0; i < tiles.size(); i++) {
            int row = i / tilesPerRow; // Row number based on index
            int col = i % tilesPerRow; // Column number based on index
            ImageView imageView = returnPic(tiles.get(i)); // Convert tile to ImageView
            if (imageView != null) {
                imageView.setFitWidth(tileWidth);
                imageView.setFitHeight(tileHeight);
                imageView.setX(X + col * (tileWidth + spacingX));
                imageView.setY(startY + row * (tileHeight + spacingY));
                plane.getChildren().add(imageView);
            }
        }
        // Calculate the next start Y position for the next section
        int numRows = (tiles.size() + tilesPerRow - 1) / tilesPerRow; // Calculate the number of rows needed
        return startY + numRows * (tileHeight + spacingY); // Return the new startY position for the next section
    }

    public static AtomicInteger Show_TilesInHand(AnchorPane plane, ArrayList<Tiles> tiles1) {
        AtomicInteger index = new AtomicInteger();
        int size = tiles1.size();
        for (int i = 0; i < size; i++) {
            GameLogic.Tiles tiles = tiles1.get(i);
            ImageView imgView = returnPic(tiles);
            imgView.setFitHeight(60); // height
            imgView.setFitWidth(40);
            Button tile = new Button("", imgView); // button also image
            tile.setLayoutX(200 + i * 50);
            tile.setLayoutY(700);
            int finalI = i;
            plane.getChildren().add(tile);
            tile.setOnAction((e) -> {
                index.set(finalI);
                System.out.println("Choice is：" + finalI + "::" + tiles.getNumber() + tiles.getType());
            });
        }
        return index;
    }


    public static ImageView returnPic(GameLogic.Tiles tiles) {
        String basePath = "file:G:\\MaJong_final\\MaJiang\\Majiang/src/GameInterface/Image/";
        String fileName = null;

        String type = tiles.getType();
        int number = tiles.getNumber();

        if ("Wan".equals(type) || "Tong".equals(type) || "Tiao".equals(type)) {
            fileName = number + type.toLowerCase() + ".png";
        } else {
            switch (type) {
                case "Dong":
                    fileName = "dong.png";
                    break;
                case "Xi":
                    fileName = "xi.png";
                    break;
                case "Nan":
                    fileName = "nan.png";
                    break;
                case "Bei":
                    fileName = "bei.png";
                    break;
                case "Zhong":
                    fileName = "zhong.png";
                    break;
                case "Fa":
                    fileName = "fa.png";
                    break;
                case "Bai":
                    fileName = "bai.png";
                    break;
            }
        }

        if (fileName != null) {
            Image img = new Image(basePath + fileName);
            ImageView imgView = new ImageView(img);
            imgView.setFitHeight(60);
            imgView.setFitWidth(40);
            return imgView;
        }
        return null;
    }
}
