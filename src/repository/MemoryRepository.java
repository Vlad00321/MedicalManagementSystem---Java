package repository;
import domain.Identifiable;

import java.lang.Iterable;
import java.util.HashMap;

public class MemoryRepository<ID, T extends Identifiable<ID>> implements IRepository<ID,T> {
    protected HashMap<ID, T> memoryElementsHashMap = new HashMap<>();

    @Override
    public void add(ID idOfElementToAdd, T validNewElement) {
        memoryElementsHashMap.put(idOfElementToAdd, validNewElement);
    }
    @Override
    public void delete(ID idToDelete){memoryElementsHashMap.remove(idToDelete);}

    @Override
    public T findById(ID idToFind) {
        return  memoryElementsHashMap.get(idToFind);
    }

    @Override
    public Iterable<T> getAll() {
        return memoryElementsHashMap.values();
    }

    @Override
    public int getSize() {
        return memoryElementsHashMap.size();
    }

    @Override
    public void update(ID ifOfElementToUpdate, T elementToUpdateWith) {
        memoryElementsHashMap.replace(ifOfElementToUpdate, elementToUpdateWith);
    }
}
