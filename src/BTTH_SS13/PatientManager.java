package BTTH_SS13;

import java.util.ArrayList;
import java.util.Comparator;

public class PatientManager {
    private ArrayList<Patient> patients;
    public PatientManager() {
        this.patients = new ArrayList<>();
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Them banh nhan thanh cong");
    }

    public void removePatient(int id) {
        boolean removed = patients.removeIf(patient -> patient.getId() == id);
        if (removed) {
            System.out.println("Xoa benh nhan thanh cong !");
        } else {
            System.out.println("Khong tim thay benh nhan co ID nay");
        }
    }

    public void updatePatient(int id, Patient patientUpdate) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == id) {
                patients.set(i, patientUpdate);
                System.out.println("Cap nhat benh nhan thanh cong!");
                return;
            }
            System.out.println("Khong tim thay ID benh nhan này");
        }
    }

    public void searchPatient(String name) {
       for (Patient p : patients) {
           if (p.getName().equals(name)) {
               System.out.println(p);
           }
       }
    }

    public void sortPatientsAge() {
        patients.sort(Comparator.comparingInt(Patient::getAge));
        System.out.println("Sorting by age");
    }

    public void sortPatientsByName() {
        patients.sort(Comparator.comparing(Patient::getName));
        System.out.println("Sorting by name");
    }

    public  void displayPatients() {
       if (patients.isEmpty()) {
           System.out.println("There is no patients in the system");
       } else {
           for (Patient p : patients) {
               System.out.println(p);
           }
       }
    }
}
