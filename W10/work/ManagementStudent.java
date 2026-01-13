package W10.work;

public class ManagementStudent extends Student {

    ManagementStudent(int rollNo, String name, int marks) {
        super(rollNo, name, marks);
    }

    @Override
    public String calculateResult() {
        return super.calculateResult();
    }

    public String calculateResult(int graceMarks) {
        int total = getMarks() + graceMarks;
        return total >= 50 ? "Pass" : "Fail";
    }
}