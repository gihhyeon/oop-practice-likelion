package level3.step1;

public class IfElseClubManager {

    public void startActivities(Member[] members) {
        for (Member member : members) {
            if (member instanceof BabyLion) {
                System.out.println(member.getName() + " / 역할: " + member.getRole());
                member.doTask();
            } else if (member instanceof Staff) {
                System.out.println(member.getName() + " / 역할: " + member.getRole());
                member.doTask();
            } else if (member instanceof Leader) {
                System.out.println(member.getName() + " / 역할: " + member.getRole());
                member.doTask();
            }

            System.out.println("-------------------");
        }
    }

    public void submitAssignments(Member[] members) {
        for (Member member : members) {
            if (member instanceof BabyLion) {
                member.submitAssignment();
            }
        }
    }
}
