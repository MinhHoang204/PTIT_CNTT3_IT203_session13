import java.util.*;

class Medicine {
    private String drugId;
    private String drugName;
    private double unitPrice;
    private int quantity;

    public Medicine(String drugId, String drugName, double unitPrice, int quantity) {
        this.drugId = drugId;
        this.drugName = drugName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getDrugId() {
        return drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return unitPrice * quantity;
    }
}

public class Bai6 {
    private static List<Medicine> medicineList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MENU KÊ ĐƠN THUỐC =====");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (<50.000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addMedicine();
                case 2 -> updateQuantity();
                case 3 -> removeMedicine();
                case 4 -> printInvoice();
                case 5 -> findCheapMedicine();
                case 6 -> System.out.println("Kết thúc chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 6);
    }

    // 1. Thêm thuốc
    private static void addMedicine() {
        System.out.print("Mã thuốc: ");
        String id = scanner.nextLine();

        for (Medicine m : medicineList) {
            if (m.getDrugId().equalsIgnoreCase(id)) {
                System.out.print("Thuốc đã tồn tại. Nhập số lượng thêm: ");
                int extra = Integer.parseInt(scanner.nextLine());
                m.setQuantity(m.getQuantity() + extra);
                System.out.println("Đã cập nhật số lượng.");
                return;
            }
        }

        System.out.print("Tên thuốc: ");
        String name = scanner.nextLine();

        System.out.print("Đơn giá: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Số lượng: ");
        int qty = Integer.parseInt(scanner.nextLine());

        medicineList.add(new Medicine(id, name, price, qty));
        System.out.println("Thêm thuốc thành công.");
    }

    // 2. Điều chỉnh số lượng
    private static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = scanner.nextLine();

        for (Medicine m : medicineList) {
            if (m.getDrugId().equalsIgnoreCase(id)) {
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(scanner.nextLine());

                if (newQty == 0) {
                    medicineList.remove(m);
                    System.out.println("Đã xóa thuốc khỏi đơn.");
                } else {
                    m.setQuantity(newQty);
                    System.out.println("Cập nhật thành công.");
                }
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    // 3. Xóa thuốc
    private static void removeMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = scanner.nextLine();

        Iterator<Medicine> iterator = medicineList.iterator();

        while (iterator.hasNext()) {
            Medicine m = iterator.next();
            if (m.getDrugId().equalsIgnoreCase(id)) {
                iterator.remove();
                System.out.println("Đã xóa thuốc.");
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    // 4. In hóa đơn
    private static void printInvoice() {

        if (medicineList.isEmpty()) {
            System.out.println("Đơn thuốc trống.");
            return;
        }

        double total = 0;

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.printf("%-10s %-20s %-10s %-10s %-15s\n",
                "Mã", "Tên", "Giá", "SL", "Thành tiền");

        for (Medicine m : medicineList) {
            double lineTotal = m.getTotalPrice();
            total += lineTotal;

            System.out.printf("%-10s %-20s %-10.0f %-10d %-15.0f\n",
                    m.getDrugId(),
                    m.getDrugName(),
                    m.getUnitPrice(),
                    m.getQuantity(),
                    lineTotal);
        }

        System.out.println("-----------------------------------------------");
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", total);

        // Xóa đơn sau khi in
        medicineList.clear();
        System.out.println("Đơn thuốc đã được làm mới cho lần kê tiếp theo.");
    }

    // 5. Tìm thuốc giá rẻ
    private static void findCheapMedicine() {

        System.out.println("Thuốc có giá dưới 50.000:");

        for (Medicine m : medicineList) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m.getDrugId() + " - " + m.getDrugName()
                        + " - " + m.getUnitPrice() + " VNĐ");
            }
        }
    }
}
