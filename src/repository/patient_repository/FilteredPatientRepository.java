package repository.patient_repository;

import domain.Patient;
import filter.AbstractFilter;
import repository.MemoryRepository;

import java.util.ArrayList;
import java.util.List;

public class FilteredPatientRepository extends MemoryRepository<Integer, Patient> {
    private AbstractFilter<Patient> patientFilter;

    public FilteredPatientRepository(AbstractFilter<Patient> filter) {this.patientFilter = filter;}

    @Override
    public Iterable<Patient> getAll(){
        List<Patient> filteredPatientsByCriteria = new ArrayList<>();
        for(Patient patient : super.getAll()){
            if(patientFilter.accept(patient))
                filteredPatientsByCriteria.add(patient);
        }
        return filteredPatientsByCriteria;
    }
}
