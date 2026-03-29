package level3.step1;

public class Main {
    public static void main(String[] args) {
        Member[] members = {
                new BabyLion("철수"),
                new Staff("영희"),
                new Leader("민석")
        };

        IfElseClubManager manager = new IfElseClubManager();
        manager.startActivities(members);
        manager.submitAssignments(members);
    }
}
