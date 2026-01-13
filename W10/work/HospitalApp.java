package W10.work;

public class HospitalApp
{
    public static void main(String[] args){
        doctor doc=new doctor(101,"Dr.donald","boneology",500.0);
        nurse nur=new nurse(201,"Nurse trump","Night",200.0);
        
        System.out.println("--Hospital System--");
        System.out.println(doc.toString()+"| Total Salary:$"+doc.calculateSalary());
        System.out.println("Doctor Salary (with 2 cases):$"+doc.calculateSalary(2));
        
        System.out.println("-------------------");
        System.out.println(nur.toString()+"| Total Salary:$"+nur.calculateSalary());
    }
}

