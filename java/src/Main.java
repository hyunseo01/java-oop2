public class Main {
    public static void main(String[] args) {
        //클래스 <-> 객체지향
        //클래스를 알려면 객체를 알아야함
        //클래스: 설계도
        //객체: 설계도대로 만들어진 하나의 실체

        //현대자동차
        //설계도(클래스) -> 차(객체)
        //현대자동차 공장 -> 객체
        //현대자동차 공장의 설계도 -> 클래스

        //메인 깔끔해야함 //메인클래스에 메인메서드말고는 다른 메서드
        //자바 <백엔드언어 <백엔드는 순수 바닐라 자바 서버
        //스프링부트 << 자바 서버개발 프레임워크
        //스프링부트에서는 이런 작업 거의다 자동으로 해줌
        //스프링부트이 사용방법만 알면 훨씬 쉽게 객체생성 제어

        Car c1 = new Car("아반뗴2025", 4, "black", "white", false); //인스턴스 선언(객체 생성)
        Car c2 = new Car("그랜져2025", "red", "white", false); //인스턴스 선언(객체 생성)
        Car c3 = new Car("소나타2025", "blue", "white", false); //인스턴스 선언(객체 생성)
        Car c4 = new Car("포트2025", "green", "white", false); //인스턴스 선언(객체 생성)\
        //업캐스팅/다운캐스팅
        Genesis c5 = new Genesis("g80", "black", "black", false);

        //공장객체를 생성해야함
        Factory f1 = new Factory("인천 현대 공장");
        f1.addCar(c1);
        f1.addCar(c2);
        f1.addCar(c3);
        f1.addCar(c4);
        f1.addCar(c5);

        f1.carList();

        f1.performanceTest();

        f1.sellCar(2);
        f1.sellCar(5);
    }
}
