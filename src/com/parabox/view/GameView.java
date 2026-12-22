package com.parabox.view;


import com.parabox.model.Box;
import com.parabox.model.Entité;
import com.parabox.model.GameModel;
import com.parabox.model.Goal;
import com.parabox.model.Player;
import com.parabox.model.Wall;
import com.parabox.theme.ThemeAssets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public final class GameView {
    private static final int TILE_SIZE = 32;
    private static final int BOARD_SIZE = 16;

    private final GameModel model;
    private final ThemeAssets assets;
    private final Pane root;

    public GameView(GameModel model, ThemeAssets assets) {
        this.model = model;
        this.assets = assets;
        this.root = new Pane();
        this.root.setPrefSize(512, 512);
    }

    public void render() {
        root.getChildren().clear();

        for (Goal goal : model.getGoals()) {
            drawImage(assets.goal(), goal.row(), goal.col());
        }

        Entité[][] map = model.getMap();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Entité entity = map[row][col];
                if (entity instanceof Box) {
                    drawImage(assets.box(), row, col);
                } else if (entity instanceof Wall) {
                    drawImage(assets.wall(), row, col);
                }
            }
        }

        Player player = model.getPlayer();
        drawImage(assets.player(), player.getRow(), player.getCol());
    }

    private void drawImage(Image image, int row, int col) {
        ImageView view = new ImageView(image);
        view.setX(col * TILE_SIZE);
        view.setY(row * TILE_SIZE);
        view.setFitWidth(root.getWidth() / BOARD_SIZE);
        view.setFitHeight(root.getHeight() / BOARD_SIZE);
        root.getChildren().add(view);
    }

    public Pane getRoot() {
        return root;
    }
}
