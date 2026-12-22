package Tools;

import Structures.Box;
import Structures.Direction;
import Structures.Entité;
import Structures.Goal;
import Structures.Player;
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

    public void move(Direction direction) {
        int targetRow = player.getRow() + direction.getRowDelta();
        int targetCol = player.getCol() + direction.getColDelta();

        if (!isInside(targetRow, targetCol)) {
            return;
        }

        Entité target = map[targetRow][targetCol];
        if (target == null) {
            movePlayer(targetRow, targetCol);
        } else if (target instanceof Box) {
            pushBox((Box) target, targetRow, targetCol, direction);
        }
    }

    private void pushBox(Box box, int boxRow, int boxCol, Direction direction) {
        int pushRow = boxRow + direction.getRowDelta();
        int pushCol = boxCol + direction.getColDelta();

        if (!isInside(pushRow, pushCol) || map[pushRow][pushCol] != null) {
            return;
        }

        map[pushRow][pushCol] = box;
        box.setRow(pushRow);
        box.setCol(pushCol);
        map[boxRow][boxCol] = null;
        movePlayer(boxRow, boxCol);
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
}
