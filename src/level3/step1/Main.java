package level3.step1;

public class Main {
    public static void main(String[] args) {
        // TODO: Member 타입 배열 members를 선언하고, BabyLion, Staff, Leader 객체를 각각 1개씩 담아보세요.
        BabyLion babyLion = new BabyLion("철수");
        Staff staff = new Staff("영희");
        Leader leader = new Leader("민석");
        Member[] members = {babyLion, staff, leader};

        // TODO: IfElseClubManager 객체를 생성 후 해당 객체의 메서드를 활용하여 예시 코드 완성하기
        IfElseClubManager manager = new IfElseClubManager();
        manager.startActivities(members);
        manager.submitAssignments(members);
    }
}
