package level2;

import level1.Member;

public class BabyLion extends Member {

    public BabyLion(String name) {
        // TODO: 부모 클래스 Member의 생성자를 호출하세요.
        super(name);

    }

    // TODO: getRole()을 활용하여 "아기사자"를 반환하는 메서드 구현하기
    @Override
    public String getRole() {
        return "아기사자";
    }

    // TODO: doTask()를 활용하여 "<이름>님은 세션을 듣고 학습합니다."를 출력하는 메서드 구현하기
    @Override
    public void doTask() {
        System.out.println(super.getName()+"님은 세션을 듣고 학습합니다.");
    }

    // TODO: 역할을 더 잘 드러내는 메서드 추가해보기
    public void question(String question) {
        System.out.println(super.getName()+"님은 질문을 합니다.");
        System.out.println("질문 내용: "+question);
    }

}