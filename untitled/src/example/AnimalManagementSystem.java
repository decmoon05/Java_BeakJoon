package example; // 패키지 선언

import java.util.List;

// 1. 인터페이스 선언
interface Flyable {
    void fly(); // 날 수 있는 기능
}

// 2. 추상 클래스 선언
abstract class Animal {
    protected String name; // protected 접근 지정자 예시

    // 생성자
    public Animal(String name) {
        this.name = name;
    }

    // 추상 메서드
    public abstract void makeSound();

    // 일반 메서드
    public void eat(String food) {
        System.out.println(name + "이(가) " + food + "(을)를 먹습니다.");
    }
}

// 3. 구체 클래스로 상속받기
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": 멍멍!");
    }
}

// 4. 다중 구현: 추상 클래스(Animal) 상속 + 인터페이스(Flyable) 구현
class Parrot extends Animal implements Flyable {
    public Parrot(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": 안녕~!");
    }

    @Override
    public void fly() {
        System.out.println(name + "이(가) 날아갑니다!");
    }
}

// 5. 제네릭 클래스 예시
class Box<T> {
    private T item;

    public void put(T item) {
        this.item = item;
    }

    public T get() {
        return this.item;
    }
}

// 6. enum 예시
enum AnimalType {
    DOG, PARROT, CAT, TIGER
}

// 7. 사용자 정의 예외
class AnimalNotFoundException extends Exception {
    public AnimalNotFoundException(String message) {
        super(message);
    }
}

// 8. 메인 클래스 (최종 실행 진입점)
class Main {

    public static void main(String[] args) {
        // (1) 객체 생성
        Dog dog = new Dog("뽀삐");
        Parrot parrot = new Parrot("짹짹이");

        // (2) 추상 클래스의 메서드 사용
        dog.makeSound();   // "뽀삐: 멍멍!"
        dog.eat("사료");    // "뽀삐이(가) 사료(을)를 먹습니다."

        parrot.makeSound(); // "짹짹이: 안녕~!"
        parrot.eat("씨앗");  // "짹짹이이(가) 씨앗(을)를 먹습니다."
        
        // (3) 인터페이스 구현 메서드 호출
        parrot.fly();       // "짹짹이이(가) 날아갑니다!"

        // (4) 제네릭 예시
        Box<Dog> dogBox = new Box<>();
        dogBox.put(dog);
        Dog storedDog = dogBox.get();
        System.out.println("상자에서 꺼낸 강아지: " + storedDog.name);

        // (5) enum 사용
        AnimalType animalType = AnimalType.DOG;
        switch (animalType) {
            case DOG:
                System.out.println("개를 선택하셨습니다.");
                break;
            case PARROT:
                System.out.println("앵무새를 선택하셨습니다.");
                break;
            default:
                System.out.println("그 외 동물.");
        }

        // (6) 사용자 정의 예외 처리
        try {
            Animal foundAnimal = findAnimalByName("뽀삐", List.of(dog, parrot));
            System.out.println("동물 찾기 성공: " + foundAnimal.name);
        } catch (AnimalNotFoundException e) {
            System.out.println("동물을 찾지 못했습니다: " + e.getMessage());
        }

        // (7) 명시적으로 예외 발생시키기
        try {
            Animal notFound = findAnimalByName("없어요", List.of(dog, parrot));
            System.out.println("동물 찾기 성공: " + notFound.name);
        } catch (AnimalNotFoundException e) {
            System.out.println("동물을 찾지 못했습니다: " + e.getMessage());
        }
    }

    // 특정 이름의 동물을 리스트에서 찾아 반환하는 메서드
    private static Animal findAnimalByName(String name, List<Animal> animals) throws AnimalNotFoundException {
        for (Animal a : animals) {
            if (a.name.equals(name)) {
                return a;
            }
        }
        throw new AnimalNotFoundException(name + " 이(가) 리스트에 없습니다.");
    }
}