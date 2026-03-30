package level2;

public class Main {
    public static void main(String[] args) {
        BabyLion babyLion = new BabyLion("철수");
        Staff staff = new Staff("영희");
        Leader leader = new Leader("민석");

        // TODO: README.md의 예시 실행 결과 형식 참고하여 출력 코드 작성해보기
        System.out.println(babyLion.getName() + " / 역할: " + babyLion.getRole());
        babyLion.doTask();
        babyLion.submitAssignment();
        babyLion.focusSession();
        System.out.println();

        System.out.println(staff.getName() + " / 역할: " + staff.getRole());
        staff.doTask();
        staff.doFeedback();
        System.out.println();

        System.out.println(leader.getName() + " / 역할: " + leader.getRole());
        leader.doTask();
        leader.communicateOutside();
    }
}