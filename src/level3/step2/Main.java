package level3.step2;

public class Main {
    public static void main(String[] args) {
        // TODO: Member 타입 배열 members를 선언하고, BabyLion, Staff, Leader 객체를 담아보세요.
        BabyLion A = new BabyLion("철수");
        Staff B = new Staff("영희");
        Leader C = new Leader("민석");
        BabyLion D = new BabyLion("하늘");
        Member[] member = {A, B, C, D};

        // TODO: ClubManager 객체를 생성 후 해당 객체의 메서드를 활용하여 예시 코드 완성하기
        ClubManager manager = new ClubManager();
        manager.startActivities(member);
        manager.submitAssignments(member);
    }
}
