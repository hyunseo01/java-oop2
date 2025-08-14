public class Car {
    //클래스의 구성요소?
    //1. 맴버변수
    //2. 게터세터(접근제어자가 프라이빗일경우)
    //3. 생성자
    //클래스는 설계도 그럼 설계도대로 객체 만들어져야하죠?
    //객체를 만들떄 기본적으로 넣어줘야하는 기본값 << 초기화
    //4. 메서드
    private String name;
    private int wheel; //바퀴 갯수
    private int handle; //핸들 갯수
    private String ExteriorColor; //외장색
    private String InteriorColor; //내장색

    private boolean IsEv; //전기차임? false면 기름차

    private boolean isTest;

    public String getName() {
        return name;
    }

    public void setWheel(int wheel) {
        this.wheel = wheel;
    }

    public void setHandle(int handle) {
        this.handle = handle;
    }

    public boolean isTest() {
        return isTest;
    }

    public void setTest(boolean test) {
        isTest = test;
    }

    //생성자
    public Car(String name, int wheel, String exteriorColor, String interiorColor, boolean isEv) {
        this.name = name;
        this.wheel = wheel;
        handle = 1;
        ExteriorColor = exteriorColor;
        InteriorColor = interiorColor;
        IsEv = isEv;
        isTest = false;
        System.out.println("차 만들어짐");
    }

    public Car(String name, String exteriorColor, String interiorColor, boolean isEv) {
        this.name = name;
        wheel = 4;
        handle = 1;
        ExteriorColor = exteriorColor;
        InteriorColor = interiorColor;
        IsEv = isEv;
        System.out.println("차 만들어짐");
    }
    
    //액셀 테스트
    public void accelerate() {
        System.out.println("차가 달립니다");   
    }
    //브레이크 테스트
    public void carBreak(){
        System.out.println("차가 멈춥니다");
    }
    //에어컨 컨트롤 테스트
    public void aircon(boolean a){
        Boolean isOn = false;
        if (isOn) {
            System.out.println("에어컨off");
            isOn = false;
        } else {
            System.out.println("에어컨 on");
            isOn = true;
        }
    }
}
