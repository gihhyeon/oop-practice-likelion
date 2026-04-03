package level2;

public class Main {
    public static void main(String[] args) {
        BabyLion babyLion = new BabyLion("찬영");
        Staff staff = new Staff("기현");
        Leader leader = new Leader("준석");

        System.out.println(babyLion.getName() + " / 역할: " + babyLion.getRole());
        babyLion.doTask();
        babyLion.submitAssignment();
        babyLion.askQuestion();
        System.out.println();

        System.out.println(staff.getName() + " / 역할: " + staff.getRole());
        staff.doTask();
        staff.giveFeedback();
        System.out.println();

        System.out.println(leader.getName() + " / 역할: " + leader.getRole());
        leader.doTask();
        leader.communicateExternally();
    }
}
