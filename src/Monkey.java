public class Monkey extends Animal{

    private String foodType;

    public Monkey(int age, double weight, String foodType) {
        super(age, weight);
        this.foodType = foodType;
    }

    public String getFoodType(){
        return foodType;
    }

    @Override
    public void eatFood() {
        System.out.println("This monkey loves " + foodType);
    }

}
