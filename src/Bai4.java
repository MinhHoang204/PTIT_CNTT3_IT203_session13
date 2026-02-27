import java.util.LinkedList;

public class Bai4 {
    private LinkedList<String> waitingList = new LinkedList<>();

    // Bệnh nhân thường -> vào cuối hàng đợi
    public void patientCheckIn(String name) {
        waitingList.addLast(name);
        System.out.println(name + " đã vào cuối hàng đợi.");
    }

    // Ca nguy kịch -> vào đầu hàng đợi
    public void emergencyCheckIn(String name) {
        waitingList.addFirst(name);
        System.out.println("" + name + " (CẤP CỨU) được đưa lên đầu hàng đợi!");
    }

    // Bác sĩ gọi bệnh nhân đầu tiên
    public void treatPatient() {
        if (waitingList.isEmpty()) {
            System.out.println("Không còn bệnh nhân nào.");
            return;
        }

        String patient = waitingList.pollFirst(); // lấy và xóa
        System.out.println("Bác sĩ đang điều trị cho: " + patient);
    }

    // Hiển thị danh sách chờ
    public void displayQueue() {
        System.out.println("Danh sách chờ hiện tại: " + waitingList);
    }

    // Hàm main mô phỏng
    public static void main(String[] args) {

        EmergencyRoom er = new EmergencyRoom();

        // 2 bệnh nhân thường đến
        er.patientCheckIn("A");
        er.patientCheckIn("B");

        er.displayQueue();

        // Xuất hiện ca nguy kịch
        er.emergencyCheckIn("C");

        er.displayQueue();

        // Bác sĩ lần lượt chữa trị
        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
        er.treatPatient(); // kiểm tra khi hết bệnh nhân
    }
}
