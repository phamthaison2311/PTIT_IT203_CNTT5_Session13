package B4_SS13_JAVA;

import java.util.LinkedList;

public class B4_SS13 {
    private LinkedList<String> queue = new LinkedList<>();

    public void patientCheckIn(String name) {
        queue.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
    }

    public void treatPatient() {
        if (!queue.isEmpty()) {
            String name = queue.removeFirst();
            if (name.equals("C")) {
                System.out.println("Đang cấp cứu: " + name);
            } else {
                System.out.println("Đang khám: " + name);
            }
        } else {
            System.out.println("Hàng đợi trống.");
        }
    }

    public static void main(String[] args) {
        B4_SS13 er = new B4_SS13();

        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}
