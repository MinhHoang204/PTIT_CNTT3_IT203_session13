import java.util.*;

class Patient {
    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Tên: " + fullName +
                ", Tuổi: " + age +
                ", Chẩn đoán: " + diagnosis;
    }
}

public class Bai5 {
    private static List<Patient> patientList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ BỆNH NHÂN =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    dischargePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 5);
    }

    // 1️. Tiếp nhận bệnh nhân
    private static void addPatient() {
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();

        // Kiểm tra trùng ID
        for (Patient p : patientList) {
            if (p.getId().equalsIgnoreCase(id)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = scanner.nextLine();

        patientList.add(new Patient(id, name, age, diagnosis));
        System.out.println("Thêm bệnh nhân thành công!");
    }

    // 2. Cập nhật chẩn đoán
    private static void updateDiagnosis() {
        System.out.print("Nhập ID cần cập nhật: ");
        String id = scanner.nextLine();

        for (Patient p : patientList) {
            if (p.getId().equalsIgnoreCase(id)) {
                System.out.print("Nhập chẩn đoán mới: ");
                String newDiagnosis = scanner.nextLine();
                p.setDiagnosis(newDiagnosis);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân!");
    }

    // 3. Xuất viện
    private static void dischargePatient() {
        System.out.print("Nhập ID cần xuất viện: ");
        String id = scanner.nextLine();

        Iterator<Patient> iterator = patientList.iterator();

        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getId().equalsIgnoreCase(id)) {
                iterator.remove();
                System.out.println("Đã xuất viện bệnh nhân.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân!");
    }

    // 4. Sắp xếp danh sách
    private static void sortPatients() {

        patientList.sort((p1, p2) -> {
            // So sánh tuổi giảm dần
            if (p2.getAge() != p1.getAge()) {
                return p2.getAge() - p1.getAge();
            }
            // Nếu tuổi bằng nhau -> so sánh tên A-Z
            return p1.getFullName().compareToIgnoreCase(p2.getFullName());
        });

        System.out.println("Danh sách sau khi sắp xếp:");
        for (Patient p : patientList) {
            System.out.println(p);
        }
    }
}
