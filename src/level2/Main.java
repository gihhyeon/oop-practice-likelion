package level2;

import level1.Member;

public class Main {
    public static void main(String[] args) {
        BabyLion babyLion = new BabyLion("철수");
        print(babyLion);
        babyLion.submitAssignment();
        babyLion.question("궁금해요!!!");

        System.out.println();

        Staff staff = new Staff("영희");
        print(staff);
        System.out.println("staff.isAssignmentSubmitted() = " + staff.isAssignmentSubmitted());
        staff.submitAssignment();
        System.out.println("staff.isAssignmentSubmitted() = " + staff.isAssignmentSubmitted());
        staff.feedback("알려줄게요~");

        System.out.println();

        Leader leader = new Leader("민석");
        print(leader);
        leader.submitAssignment();
        leader.communicate("소통합시다^^");

        // TODO: README.md의 예시 실행 결과 형식 참고하여 출력 코드 작성해보기
    }

    static void print(Member member) {
        System.out.println(member.getName() + " / 역할: " + member.getRole());
        member.doTask();
    }
}