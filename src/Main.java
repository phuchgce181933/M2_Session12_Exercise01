import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            showMenu();

            choice = inputInt("Nhập lựa chọn: ");

            switch (choice) {

                case 1:
                    addStaff();
                    break;

                case 2:
                    displayAll();
                    break;

                case 3:
                    updateStaff();
                    break;

                case 4:
                    deleteStaff();
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }

    // MENU
    public static void showMenu() {

        System.out.println("\n========= EDUCAREER MANAGEMENT =========");
        System.out.println("1. Thêm nhân viên");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Cập nhật nhân viên");
        System.out.println("4. Xóa nhân viên");
        System.out.println("5. Thoát");
    }

    // ADD STAFF
    public static void addStaff() {

        System.out.println("\n1. Thêm Giảng viên");
        System.out.println("2. Thêm Nhân viên hành chính");

        int type = inputInt("Chọn loại: ");

        String id = inputString("Nhập ID: ");
        String name = inputString("Nhập tên: ");
        double baseSalary = inputDouble("Nhập lương cơ bản: ");

        switch (type) {

            case 1:
                int hours = inputInt("Nhập số giờ dạy: ");

                Lecturer lecturer = new Lecturer(
                        id,
                        name,
                        baseSalary,
                        hours
                );

                staffList.add(lecturer);

                System.out.println("Đã thêm Giảng viên!");
                break;

            case 2:
                double bonus = inputDouble("Nhập bonus: ");

                AdminStaff admin = new AdminStaff(
                        id,
                        name,
                        baseSalary,
                        bonus
                );

                staffList.add(admin);

                System.out.println("Đã thêm Nhân viên hành chính!");
                break;

            default:
                System.out.println("Loại không hợp lệ!");
        }
    }

    // DISPLAY
    public static void displayAll() {

        if (staffList.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.println("\n========= DANH SÁCH NHÂN VIÊN =========");

        for (Staff staff : staffList) {

            staff.displayInfo();

            // Runtime Polymorphism
            System.out.println(
                    "Lương thực nhận: " +
                            staff.calculateTotalSalary()
            );

            // Interface
            if (staff instanceof ICapability) {
                ICapability capability = (ICapability) staff;
                capability.checkPerformance();
            }

            System.out.println("--------------------------------");
        }
    }

    // UPDATE
    public static void updateStaff() {

        String id = inputString("Nhập ID cần cập nhật: ");

        Staff found = findById(id);

        if (found == null) {
            System.out.println("Không tìm thấy nhân viên!");
            return;
        }

        String newName = inputString("Nhập tên mới: ");
        double newSalary = inputDouble("Nhập lương mới: ");

        found.setName(newName);
        found.setBaseSalary(newSalary);

        if (found instanceof Lecturer) {

            int newHours = inputInt("Nhập số giờ dạy mới: ");

            Lecturer lecturer = (Lecturer) found;
            lecturer.setTeachingHours(newHours);

        } else if (found instanceof AdminStaff) {

            double newBonus = inputDouble("Nhập bonus mới: ");

            AdminStaff admin = (AdminStaff) found;
            admin.setBonus(newBonus);
        }

        System.out.println("Cập nhật thành công!");
    }

    // DELETE
    public static void deleteStaff() {

        String id = inputString("Nhập ID cần xóa: ");

        Staff found = findById(id);

        if (found == null) {
            System.out.println("Không tìm thấy nhân viên!");
            return;
        }

        staffList.remove(found);

        System.out.println("Xóa thành công!");
    }

    // FIND BY ID
    public static Staff findById(String id) {

        for (Staff staff : staffList) {

            if (staff.getId().equalsIgnoreCase(id)) {
                return staff;
            }
        }

        return null;
    }

    // INPUT STRING
    public static String inputString(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }

    // INPUT INT
    public static int inputInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    // INPUT DOUBLE
    public static double inputDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số!");
            }
        }
    }
}