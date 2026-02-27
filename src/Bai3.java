import java.util.*;

public class Bai3 {
    // Phương thức Generic static
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {

        List<T> result = new ArrayList<>();

        // Dùng HashSet để tăng tốc độ tìm kiếm
        Set<T> setB = new HashSet<>(listB);

        for (T item : listA) {
            if (setB.contains(item) && !result.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        List<Integer> khoaNoi = Arrays.asList(101, 102, 105);
        List<Integer> khoaNgoai = Arrays.asList(102, 105, 108);

        List<Integer> commonIDs = findCommonPatients(khoaNoi, khoaNgoai);
        System.out.println("Bệnh nhân chung (ID): " + commonIDs);

        List<String> bhytNoi = Arrays.asList("DN01", "DN02", "DN03");
        List<String> bhytNgoai = Arrays.asList("DN02", "DN04");

        List<String> commonBHYT = findCommonPatients(bhytNoi, bhytNgoai);
        System.out.println("Bệnh nhân chung (BHYT): " + commonBHYT);
    }
}
