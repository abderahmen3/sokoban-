package Tools;

import Structures.Direction;

public final class GameController {
    private final GameModel model;
    private final CommandInvoker invoker;

    public GameController(GameModel model, CommandInvoker invoker) {
        this.model = model;
        this.invoker = invoker;
    }

    public void move(Direction direction) {
        invoker.execute(new MoveCommand(model, direction));
    }

    public boolean isWon() {
        return model.isWon();
    }
}
