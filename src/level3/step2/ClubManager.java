package level3.step2;

public class ClubManager {

    public void startActivities(Member[] members) {
        for (Member member : members) {
            // TODO: "<이름> / 역할: <역할>" 형식으로 출력하세요.
            System.out.println(member.getName() + " / 역할: " + member.getRole());
            // TODO: 타입을 구분하지 말고, 공통 메서드 doTask()를 호출하세요.
            member.doTask();
            System.out.println("-------------------");
        }
    }

    public void submitAssignments(Member[] members) {
        for (Member member : members) {
            // TODO: BabyLion 타입인 경우에만 submitAssignment()를 호출하세요.
            if (member instanceof BabyLion) member.submitAssignment();
        }
    }
}
