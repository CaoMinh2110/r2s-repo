package session01.lab01;

public class Test {
    public static void main(String[] args) {
        Circle circle = new Circle();

        circle.radius = 12;

        System.out.printf("Area of the circle: %.2f", circle.getArea());
    }
}
