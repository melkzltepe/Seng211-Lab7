public class TestCalculator {

    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        int result1 = c1.add(1, 5);
        double result2 = c1.add(1.5, 6.7);
        int result3 = c1.add(5, 9, 6);
        System.out.println("add(int, int): " + result1);
        System.out.println("add(double, double): " + result2);
        System.out.println("add(int, int, int): " + result3);
    }
}
