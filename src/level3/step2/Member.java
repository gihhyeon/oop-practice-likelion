package level3.step2;

public abstract class Member {
    private final String name;
    private boolean assignmentSubmitted;

    public Member(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
        }
        this.name = name;
        this.assignmentSubmitted = false;
    }

    public String getName() {
        return name;
    }

    public boolean isAssignmentSubmitted() {
        return assignmentSubmitted;
    }

    public void submitAssignment() {
        if (!assignmentSubmitted) {
            assignmentSubmitted = true;
            System.out.println(name + "님이 과제를 제출했습니다.");
            return;
        }
        System.out.println(name + "님은 이미 과제를 제출했습니다.");
    }

    public abstract String getRole();

    public abstract void doTask();
}
