public class AdminStaff extends Staff implements ICapability {

    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        System.out.println("Nhân viên hành chính hoàn thành công việc đúng hạn.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bonus: " + bonus);
        System.out.println("Tổng lương: " + calculateTotalSalary());
        System.out.println("Loại: Nhân viên hành chính");
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}