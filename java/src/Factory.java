import java.util.ArrayList;
import java.util.Scanner;

public class Factory{
    //공장에 있어야하는 제일 중요한거
    //차
    //차라는 객체가 담겨야하죠?
    //여러개(리스트)형식으로 우리가 아까만든 차가 담긴다

    String name;

    ArrayList<Car> cars = new ArrayList<>();

    public Factory(String name) {
        this.name = name;
    }

    //0. 차를 추가하는 메서드
    public void addCar(Car car){
        cars.add(car);
    }

    //매서드 뭐가 있어야함??
    //1. 우리 공장이 보유중인 차 리스트
    public void carList(){
        for (int i = 0; i < cars.size(); i++) {
            System.out.printf("%d번 %s\n", i+1, cars.get(i).getName());
        }
    }

    //2. 성능테스트
    public void performanceTest(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("몇번? : ");
        int num = scanner.nextInt();

        //뜸금없이 갑자기 다른 클래스의 메서드가 아무문제없이 호출이 되는 상황?
        //이유를 찾아야함
        //보고 이해할수 있으면 됨
        //가져올떄 아무문제 없이 자식클래스의 메서드를 가져올수 있게 설계된경우
        //다형성이라고부름
        cars.get(num-1).accelerate();
        cars.get(num-1).carBreak();
        cars.get(num-1).aircon(true);
        cars.get(num-1).aircon(false);
        System.out.println(num + "번쩨 차의 성능테스트 완료");
        cars.get(num-1).setTest(true);
    }

    //3. 출고
    //개별출고
    public void sellCar(int num){
        if (cars.get(num-1).isTest()) {
            System.out.println(num + "번쨰 차가 출고됨");
            cars.remove(num-1);
        } else {
            System.out.println(num+ "번쨰 차의 " + "성능테스트를 먼저 진행해주세요");
        }
    }
}
