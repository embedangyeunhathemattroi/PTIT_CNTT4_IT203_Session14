import java.util.*;

class Patient {
    String name;
    int severity;
    int arrivalTime;

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return name + " (Mức " + severity + ", đến lúc " + arrivalTime + ")";
    }
}

public class TriageSystem {
    public static void main(String[] args) {
        Set<Patient> queue = new TreeSet<>(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {

                if (p1.severity != p2.severity) {
                    return p1.severity - p2.severity;

                }

                return p1.arrivalTime - p2.arrivalTime;

            }
        });
        queue.add(new Patient("Bệnh nhân A", 3, 800)); // 8:00
        queue.add(new Patient("Bệnh nhân B", 1, 815)); // 8:15
        queue.add(new Patient("Bệnh nhân C", 1, 805)); // 8:05
        System.out.println("Thứ tự xử lý cấp cứu:");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}