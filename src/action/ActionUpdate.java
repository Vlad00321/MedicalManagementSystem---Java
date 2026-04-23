package action;

import domain.Identifiable;
import repository.IRepository;

public class ActionUpdate<ID,T extends Identifiable<ID>> implements IAction<ID,T> {
    private T oldElement;
    private T newElement;
    private IRepository<ID,T> elementsRepository;

    public ActionUpdate(T oldElement, T newElement, IRepository<ID, T> elementsRepository) {
        this.oldElement = oldElement;
        this.newElement = newElement;
        this.elementsRepository = elementsRepository;
    }

    @Override
    public void executeUndo() {
        this.elementsRepository.update(oldElement.getId(), oldElement);
    }

    @Override
    public void executeRedo() {
        this.elementsRepository.update(newElement.getId(), newElement);
    }
}
