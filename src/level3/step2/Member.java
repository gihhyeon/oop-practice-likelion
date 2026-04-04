package level3.step2;

public abstract class Member {

    // TODO: 캡슐화에 적절한 접근 제어자를 사용하세요.
    private String name;
    private boolean assignmentSubmitted;

    public Member(String name) {
        // TODO: name이 null이거나, 빈 문자열이거나, 공백만 있는 문자열이면 IllegalArgumentException 예외를 발생시키세요.
        if (name == null || name == "" || name == " ") {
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
        // TODO: 과제 제출 로직을 작성하세요.
        if(assignmentSubmitted == false) {
            assignmentSubmitted = true;
            System.out.println(name + "님이 과제를 제출했습니다.");
        } else {
            System.out.println(name + "님은 이미 과제를 제출했습니다.");
        }
    }

    public boolean canSubmit() {
        return false;
    }

    // TODO: getRole(), doTask()를 추상 메서드로 선언하세요.
    public abstract String getRole();
    public abstract void doTask();
}