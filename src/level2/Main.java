package level2;

public class Main {
    public static void main(String[] args) {
        BabyLion babyLion = new BabyLion("철수");
        Staff staff = new Staff("영희");
        Leader leader = new Leader("민석");

        // 아기사자 출력
        System.out.println(babyLion.getName() + " / " + "역할: " + babyLion.getRole());
        babyLion.doTask();
        babyLion.submitAssignment();
        babyLion.study();
        System.out.println();

        // 운영진 출력
        System.out.println(staff.getName() + " / " + "역할: " + staff.getRole());
        staff.doTask();
        staff.checkAssignments();
        System.out.println();

        // 대표 출력
        System.out.println(leader.getName() + " / " + "역할: " + leader.getRole());
        leader.doTask();
        leader.connectWithOutside();
    }
}