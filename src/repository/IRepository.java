package repository;

import domain.Identifiable;

public interface IRepository <ID, T extends Identifiable<ID>>{
    void add(ID idOfElementToAdd, T validNewElement);
    void delete(ID idToDelete);
    Iterable<T> getAll();
    T findById(ID idToFind);
    int getSize();
    void update(ID idOfElementToUpdate, T elementToUpdateWith);
}
