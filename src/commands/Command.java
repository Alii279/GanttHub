package commands;

public interface Command {

    //https://refactoring.guru/design-patterns/command/java/example
    //consider also just extending java.lang.Runnable or javax.swing.Action

    public abstract void execute();

}
