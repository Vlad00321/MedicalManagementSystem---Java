package repository.patient_repository;

import domain.Patient;
import repository.MemoryRepository;

public class PatientRepository extends MemoryRepository<Integer, Patient> {

}
//package repository;

//import domain.Patient;
//import java.util.ArrayList;
//
//public class PatientRepository {
//    private ArrayList<Patient> listOfPatients = new ArrayList<>();
//
//    public PatientRepository() {
//
//    }
//    public ArrayList<Patient> getAllPatients() {
//        return listOfPatients;
//    }
//
//    public void addPatient(Patient newPatient){
//        for(Patient p : listOfPatients) {
//            if (newPatient.equals(p)) {
//                System.out.println("Patient alrready exists.");
//                return;
//            }
//        }
//        listOfPatients.add(newPatient);
//        System.out.println("Patient has been added.");
//    }
//
//    public void updatePatientById(int id, String newName, String newEmail, String newTelephoneNumber){
//        for(Patient p : listOfPatients){
//            if(p.getId() == id){
//                p.setName(newName);
//                p.setEmail(newEmail);
//                p.setTelephoneNumber(newTelephoneNumber);
//                System.out.println("Updated Patient successfully");
//                return;
//            }
//        }
//        System.out.println("There is no patient with the given id.");
//    }
//
//    public void removePatientById(int id){
//        for(Patient patient : listOfPatients){
//            if(patient.getId() == id){
//                listOfPatients.remove(patient);
//                System.out.println("Removed patient successfully");
//                break;
//            }
//        }
//        System.out.println("There is no patient with the given id.");
//    }
//}
