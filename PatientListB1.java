import java.util.*;

public class PatientListB1 {
    public static void main(String[] args) {
        Set<String> patients = new LinkedHashSet<>();
        String[] input = {
                "Nguyen Van A – Yen Bai",
                "Tran Thi B – Thai Binh",
                "Nguyen Van A – Yen Bai",
                "Le Van C – Hung Yen"
        };

        for (String string : input) {
            patients.add(string);

        }

        System.out.println("danh sách gọi khám");
        for (String string : patients) {
            System.out.println(string);

        }
    }

}