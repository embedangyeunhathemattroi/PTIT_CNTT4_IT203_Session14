import java.util.*;

class Patient {
    String name;
    int age;
    String department;

    public Patient(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    @Override
    public String toString() {
        return name + " (" + age + " tuổi)";
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        List<Patient> patients = Arrays.asList(
                new Patient("Lan", 30, "Tim mạch"),
                new Patient("Hùng", 45, "Nội tiết"),
                new Patient("Mai", 28, "Tim mạch"));
        Map<String, List<Patient>> departmentMap = new HashMap<>();
        for (Patient p : patients) {

            if (!departmentMap.containsKey(p.department)) {

                departmentMap.put(p.department, new ArrayList<>());
            }
            departmentMap.get(p.department).add(p);
        }

        System.out.println("Danh sách theo khoa:");
        for (Map.Entry<String, List<Patient>> entry : departmentMap.entrySet()) {
            System.out.println("Khoa " + entry.getKey() + " -> " + entry.getValue());
        }

        String maxDepartment = "";
        int maxCount = 0;

        for (Map.Entry<String, List<Patient>> entry : departmentMap.entrySet()) {

            int size = entry.getValue().size();

            if (size > maxCount) {
                maxCount = size;
                maxDepartment = entry.getKey();
            }
        }

        System.out.println("\nKhoa " + maxDepartment
                + " đang đông nhất (" + maxCount + " bệnh nhân)");
    }
}