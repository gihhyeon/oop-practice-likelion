package level2;

import level1.Member;

public class Staff extends Member {

    public Staff(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "운영진";
    }

    @Override
    public void doTask() {
        System.out.println(getName() + "님은 세션 자료를 준비하고 발표를 진행합니다.");
    }

    public void giveFeedback() {
        System.out.println(getName() + "님이 과제 피드백을 제공합니다.");
    }
}
