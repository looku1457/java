import java.util.Arrays;

public class Main {
    public static void main() {
        System.out.println("** 시험 준비 **");

        Inspector inspector1 = new Inspector();
        Manager manager1 = new Manager();
        Student student1 = new Student(1,0,0,1);


        inspector1.confiscate(student1);
        inspector1.giveAssetToManager(manager1);
        student1.startStudy();
        student1.endStudy();
        manager1.giveAsset(student1);




    }
}