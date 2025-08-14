public class Genesis extends Car{

    //멤버변수가 없음
    //부모 클래스인 car에 이미 변수들이 다 있어서 굳이 안만듬

    public Genesis(String name, String exteriorColor, String interiorColor, boolean isEv) {
        //super() 슈퍼메서드 // 부모클래스의 맴버변수를 가지고 온다
        //자식클래스의 생성자에 작성됨
        super(name, exteriorColor, interiorColor, isEv);
        setWheel(4);
        setHandle(1);
        setTest(false);
    }

    //제네시스는 고급차
    @Override
    public void accelerate() {
        System.out.println("차가 부드럽게 달립니다");
    }
    //브레이크 테스트
    @Override
    public void carBreak(){
        System.out.println("차가 부드럽게 멈춥니다");
    }
}
