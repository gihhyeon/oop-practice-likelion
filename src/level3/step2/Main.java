package level3.step2;

public class Main {
    public static void main(String[] args) {
        Member[] members = {
                new BabyLion("철수"),
                new Staff("영희"),
                new Leader("민석"),
                new BabyLion("하늘")
        };

        ClubManager manager = new ClubManager();
        manager.startActivities(members);
        manager.submitAssignments(members);
    }
}
