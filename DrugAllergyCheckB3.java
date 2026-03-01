import java.util.*;

public class DrugAllergyCheckB3 {
    public static void main(String[] args) {
        Set<String> DrugAllergyCheck = new HashSet<>(Arrays.asList(
                "Aspirin", "Caffeine", "Paracetamol"));

        Set<String> allergy = new HashSet<>(Arrays.asList(
                "Penicillin", "Aspirin"));

        Set<String> warning = new HashSet<>(DrugAllergyCheck);
        warning.retainAll(allergy);

        Set<String> safe = new HashSet<>(DrugAllergyCheck);
        warning.removeAll(allergy);

        System.out.println("Canh bao di ung" + warning);
        System.out.println("Thành phần an toàn: " + safe);

    }

}
