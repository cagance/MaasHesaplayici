
public class SalaryCalculator {
    private static final int CURRENT_YEAR = 2021;

    public static double calculateTax(Employee employee) {
        return (employee.getSalary() < 1000) ? 0 : employee.getSalary() * 0.03;
    }

    public static double calculateBonus(Employee employee) {
        return (employee.getWorkHours() > 40)
                ? (employee.getWorkHours() - 40) * 30
                : 0;
    }

    public static double calculateRaise(Employee employee) {
        int yearsWorked = CURRENT_YEAR - employee.getHireYear();

        if (yearsWorked < 10) {
            return employee.getSalary() * 0.05;
        } else if (yearsWorked < 20) {
            return employee.getSalary() * 0.10;
        } else {
            return employee.getSalary() * 0.15;
        }
    }

    public static void printReport(Employee employee) {
        double tax = calculateTax(employee);
        double bonus = calculateBonus(employee);
        double raise = calculateRaise(employee);

        double salaryWithTaxAndBonus = employee.getSalary() - tax + bonus;
        double totalSalary = employee.getSalary() + raise + bonus - tax;

        System.out.println("Adı : " + employee.getName());
        System.out.println("Maaşı : " + employee.getSalary());
        System.out.println("Çalışma Saati : " + employee.getWorkHours());
        System.out.println("Başlangıç Yılı : " + employee.getHireYear());
        System.out.println("Vergi : " + tax);
        System.out.println("Bonus : " + bonus);
        System.out.println("Maaş Artışı : " + raise);
        System.out.println("Vergi ve Bonuslar ile birlikte maaş : " + salaryWithTaxAndBonus);
        System.out.println("Toplam Maaş : " + totalSalary);
    }
}
