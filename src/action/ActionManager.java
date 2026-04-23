package action;

import domain.Identifiable;

import java.util.Stack;

public class ActionManager<ID,T extends Identifiable<ID>> {
    private Stack<IAction<ID,T>> undoStack = new Stack<>();
    private Stack<IAction<ID,T>> redoStack = new Stack<>();

    public void executeAction(IAction<ID,T> action){
        action.executeRedo();
        undoStack.push(action);
        redoStack.clear();
    }
    public void undo(){
        if(!undoStack.isEmpty()){
            IAction<ID,T> action = undoStack.pop();
            action.executeUndo();
            redoStack.push(action);
        }
    }
    public void redo(){
        if(!redoStack.isEmpty()){
            IAction<ID,T>action = redoStack.pop();
            action.executeRedo();
            undoStack.push(action);
        }
    }
    public boolean canRedo(){
        return !redoStack.isEmpty();
    }
    public boolean canUndo(){
        return !undoStack.isEmpty();
    }
}
