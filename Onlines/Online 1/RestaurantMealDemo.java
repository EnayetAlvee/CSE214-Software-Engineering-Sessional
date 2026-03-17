
abstract class Meal{
    public String name;
    //public double price;
    public String starter;
    public String maindish;
    public String dessert;
    public void printmeal(){
        
    }
    // void setName(String name){
    //     this.name = name;
    // }
    // void setStarter(String starter){
    //     this.starter = starter;
    // }
    // void setMaindish(String maindish){
    //     this.maindish = maindish;
    // }
    // void setDessert(String dessert){
    //     this.dessert = dessert;
    // }

}

class BengaliMeal extends Meal{
    String name="Bengali Meal";
    String starter="vegetable";
    String maindish="rice";
    String dessert="sweet";
    public void printmeal(){
        System.out.println("Name: "+name);
        System.out.println("Starter: "+starter);
        System.out.println("Maindish: "+maindish);
        System.out.println("Dessert: "+dessert);
    }
}
class ChieneseMeal extends Meal{
    String name="chineese Meal";
    String starter="soup";
    String maindish="Peking Duck";
    String dessert="pudding";
    public void printmeal(){
        System.out.println("Name: "+name);
        System.out.println("Starter: "+starter);
        System.out.println("Maindish: "+maindish);
        System.out.println("Dessert: "+dessert);
    }
}

class Builder{
    public Meal meal;
    
    public Meal setMeal(String s){
        if(s.equals("Bengali")){
            meal = new BengaliMeal();
        }
        else if(s.equals("Chienese")){
            meal = new ChieneseMeal();
        }
        return meal;
    }

}


public class RestaurantMealDemo {
    public static void main(String[] args) {
        //take input a string
        String s = "Bengali";
        Builder b = new Builder();
        Meal m=b.setMeal(s);
        m.printmeal();
    }
}



