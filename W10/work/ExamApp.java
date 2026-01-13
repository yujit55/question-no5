package W10.work;


 public class ExamApp {
    public static void main(String[] args) {
        ScienceStudent science = new ScienceStudent(101, "ram", 46);
        ManagementStudent management = new ManagementStudent(102, "sam", 32);

        System.out.println(science);
        System.out.println("Science Result: " + science.calculateResult());
        System.out.println("Science Result with Grace: " + science.calculateResult(3));

        System.out.println(management);
        System.out.println("Management Result: " + management.calculateResult());
        System.out.println("Management Result with Grace: " + management.calculateResult(12));
    }
}