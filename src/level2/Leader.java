package level2;

import level1.Member;

public class Leader extends Member {

    public Leader(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "대표";
    }

    @Override
    public void doTask() {
        System.out.println(getName() + "님은 운영 현황을 파악하고 방향을 조율합니다.");
    }

    public void communicateExternally() {
        System.out.println(getName() + "님이 외부 대학과 소통합니다.");
    }
}
