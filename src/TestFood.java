public class TestFood {

    public static void main(String[] args) {
        MainDish mainDish = new MainDish("Kuru fasulye", 100, false);
        Dessert dessert = new Dessert("Sütlü nuriye", 70, true);
        Drink drink = new Drink("Rize çayı", 20, false);

        mainDish.describe();
        dessert.describe();
        drink.describe();
    }
}
