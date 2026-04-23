package action;

import domain.Identifiable;
import repository.IRepository;

public class ActionAdd<ID,T extends Identifiable<ID>> implements IAction<ID,T> {
    private T addedElement;
    private IRepository<ID,T> elementsRepository;

    public ActionAdd(T addedElement, IRepository<ID, T> elementsRepository) {
        this.addedElement = addedElement;
        this.elementsRepository = elementsRepository;
    }

    @Override
    public void executeUndo() {
        elementsRepository.delete(addedElement.getId());
    }

    @Override
    public void executeRedo() {
        elementsRepository.add(addedElement.getId(), addedElement);
    }
}
