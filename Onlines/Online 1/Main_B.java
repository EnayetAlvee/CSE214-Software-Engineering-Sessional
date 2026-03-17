

 class Meal {
    private String starter;
    private String mainDish;
    private String dessert;

    public void setStarter(String starter) {
        this.starter = starter;
    }

    public void setMainDish(String mainDish) {
        this.mainDish = mainDish;
    }

    public void setDessert(String dessert) {
        this.dessert = dessert;
    }

    @Override
    public String toString() {
        return "Starter: " + starter + ", Main Dish: " + mainDish + ", Dessert: " + dessert;
    }
}

 interface MealBuilder {
    void buildStarter();
    void buildMainDish();
    void buildDessert();
    Meal getMeal();
}

 class BengaliMealBuilder implements MealBuilder {
    private Meal meal;

    public BengaliMealBuilder() {
        this.meal = new Meal();
    }

    @Override
    public void buildStarter() {
        meal.setStarter("Vegetable");
    }

    @Override
    public void buildMainDish() {
        meal.setMainDish("Chicken Curry");
    }

    @Override
    public void buildDessert() {
        meal.setDessert("Sweet Curd");
    }

    @Override
    public Meal getMeal() {
        return this.meal;
    }
}

 class ChineseMealBuilder implements MealBuilder {
    private Meal meal;

    public ChineseMealBuilder() {
        this.meal = new Meal();
    }

    @Override
    public void buildStarter() {
        meal.setStarter("Soup");
    }

    @Override
    public void buildMainDish() {
        meal.setMainDish("Peking Duck");
    }

    @Override
    public void buildDessert() {
        meal.setDessert("Pudding");
    }

    @Override
    public Meal getMeal() {
        return this.meal;
    }
}
 class MealDirector {
    private MealBuilder mealBuilder;

    public MealDirector(MealBuilder mealBuilder) {
        this.mealBuilder = mealBuilder;
    }

    public void constructMeal() {
        mealBuilder.buildStarter();
        mealBuilder.buildMainDish();
        mealBuilder.buildDessert();
    }

    public Meal getMeal() {
        return mealBuilder.getMeal();
    }
}
public class Main_B {
    public static void main(String[] args) {
        MealBuilder bengaliMealBuilder = new BengaliMealBuilder();
        MealDirector bengaliMealDirector = new MealDirector(bengaliMealBuilder);
        bengaliMealDirector.constructMeal();
        Meal bengaliMeal = bengaliMealDirector.getMeal();
        System.out.println("Bengali Meal: " + bengaliMeal);

        MealBuilder chineseMealBuilder = new ChineseMealBuilder();
        MealDirector chineseMealDirector = new MealDirector(chineseMealBuilder);
        chineseMealDirector.constructMeal();
        Meal chineseMeal = chineseMealDirector.getMeal();
        System.out.println("Chinese Meal: " + chineseMeal);
    }
}
