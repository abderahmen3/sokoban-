package Tools;

public final class CommandInvoker {
    public void execute(GameCommand command) {
        command.execute();
    }
}
