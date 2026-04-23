package action;

import domain.Identifiable;
import repository.IRepository;

public class ActionRemove<ID,T extends Identifiable<ID>> implements IAction<ID, T> {
    private T deletedElement;
    private IRepository<ID,T> elementsRepository;

    public ActionRemove(T deletedElement, IRepository<ID, T> elementsRepository) {
        this.deletedElement = deletedElement;
        this.elementsRepository = elementsRepository;
    }

    @Override
    public void executeUndo() {
        this.elementsRepository.add(deletedElement.getId(),deletedElement);
    }

    @Override
    public void executeRedo() {
        this.elementsRepository.delete(deletedElement.getId());
    }
}
