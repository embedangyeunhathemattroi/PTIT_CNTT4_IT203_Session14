import java.util.*;

public class DrugLookupB2 {
    public static void main(String[] args) {

        Map<String, String> drugList = new HashMap<>();
        drugList.put("T01", "Paracetamol");
        drugList.put("T02", "Ibuprofen");
        drugList.put("T03", "Amoxicillin");
        drugList.put("T04", "Aspirin");
        drugList.put("T05", "Vitamin C");

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ma thuoc:");
        String code = sc.nextLine();

        if (drugList.containsKey(code)) {
            System.out.println("Ten thuoc" + drugList.get(code));

        } else {
            System.out.println("thuoc ko ton tai");
        }

    }

}