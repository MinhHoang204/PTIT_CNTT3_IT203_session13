import java.util.*;

public class Bai2 {
    public static List<String> getUniqueSortedMedicines(List<String> medicines) {
        // TreeSet vừa loại trùng vừa tự động sắp xếp
        Set<String> uniqueSet = new TreeSet<>(medicines);

        // Chuyển lại thành List
        return new ArrayList<>(uniqueSet);
    }
    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Paracetamol",
                "Ibuprofen",
                "Panadol",
                "Paracetamol",
                "Aspirin",
                "Ibuprofen"
        );
        System.out.println("Input: " + input);
        List<String> result = getUniqueSortedMedicines(input);
        System.out.println("Output: " + result);
    }
}
