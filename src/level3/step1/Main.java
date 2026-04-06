package level3.step1;

public class Main {
    public static void main(String[] args) {
        Member[] members = {
                new BabyLion("찬영"),
                new Staff("기현"),
                new Leader("준석")
        };

        IfElseClubManager manager = new IfElseClubManager();
        manager.startActivities(members);
        System.out.println();
        manager.submitAssignments(members);
    }
}
