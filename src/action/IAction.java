package action;

public interface IAction<ID,T> {
    void executeUndo();
    void executeRedo();
}
