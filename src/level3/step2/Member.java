package level3.step2;

public abstract class Member {

    private String name;
    private boolean assignmentSubmitted;

    public Member(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("이름은 null이거나 빈 문자열일 수 없습니다.");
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
        if (assignmentSubmitted) {
            System.out.println(name + "님은 이미 과제를 제출했습니다.");
        } else {
            assignmentSubmitted = true;
            System.out.println(name + "님이 과제를 제출했습니다.");
        }
    }

    public abstract String getRole();
    public abstract void doTask();
}
