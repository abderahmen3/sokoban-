package com.parabox.model;


import java.util.List;

public final class GameModel {
    private final Entité[][] map;
    private final List<Goal> goals;
    private final Player player;

    public GameModel(Entité[][] map, List<Goal> goals, Player player) {
        this.map = map;
        this.goals = List.copyOf(goals);
        this.player = player;
    }

    public boolean move(Direction direction) {
        int targetRow = player.getRow() + direction.getRowDelta();
        int targetCol = player.getCol() + direction.getColDelta();

        if (!isInside(targetRow, targetCol)) {
            return false;
        }

        Entité target = map[targetRow][targetCol];
        if (target == null) {
            movePlayer(targetRow, targetCol);
            return true;
        } else if (target instanceof Box) {
            return pushBox((Box) target, targetRow, targetCol, direction);
        }
        return false;
    }

    private boolean pushBox(Box box, int boxRow, int boxCol, Direction direction) {
        int pushRow = boxRow + direction.getRowDelta();
        int pushCol = boxCol + direction.getColDelta();

        if (!isInside(pushRow, pushCol) || map[pushRow][pushCol] != null) {
            return false;
        }

        map[pushRow][pushCol] = box;
        box.setRow(pushRow);
        box.setCol(pushCol);
        map[boxRow][boxCol] = null;
        movePlayer(boxRow, boxCol);
        return true;
    }

    private void movePlayer(int row, int col) {
        player.setRow(row);
        player.setCol(col);
    }

    private boolean isInside(int row, int col) {
        return row >= 0 && row < map.length
                && col >= 0 && col < map[row].length;
    }

    public boolean isWon() {
        if (goals.isEmpty()) {
            return false;
        }

        for (Goal goal : goals) {
            if (!(map[goal.row()][goal.col()] instanceof Box)) {
                return false;
            }
        }
        return true;
    }

    public Entité[][] getMap() {
        return map;
    }

    public List<Goal> getGoals() {
        return goals;
    }

    public Player getPlayer() {
        return player;
    }

    public Snapshot captureState() {
        Entité[][] mapSnapshot = new Entité[map.length][];
        for (int row = 0; row < map.length; row++) {
            mapSnapshot[row] = map[row].clone();
        }
        return new Snapshot(mapSnapshot, player.getRow(), player.getCol());
    }

    public void restore(Snapshot snapshot) {
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                Entité entity = snapshot.map()[row][col];
                map[row][col] = entity;
                if (entity instanceof Box box) {
                    box.setRow(row);
                    box.setCol(col);
                }
            }
        }
        player.setRow(snapshot.playerRow());
        player.setCol(snapshot.playerCol());
    }

    public record Snapshot(Entité[][] map, int playerRow, int playerCol) {
    }
}
