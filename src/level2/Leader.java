package level2;

import level1.Member;

public class Leader extends Member {

    public Leader(String name) {
        // TODO: 부모 클래스 Member의 생성자를 호출하세요.
        super(name);
    }

    // TODO: getRole()을 활용하여 "대표"를 반환하는 메서드 구현하기
    @Override
    public String getRole() {
        return "대표";
    }

    // TODO: doTask()를 활용하여 "<이름>님은 운영 현황을 파악하고 방향을 조율합니다."를 출력하는 메서드 구현하기
    @Override
    public void doTask() {
        System.out.println(getName() + "님은 운영 현황을 파악하고 방향을 조율합니다.");
    }

    // TODO: 역할을 더 잘 드러내는 메서드 추가해보기
    public void communicateOutside(){
        System.out.println(getName() + "님은 외부 대학과 소통중입니다.");
    }
}