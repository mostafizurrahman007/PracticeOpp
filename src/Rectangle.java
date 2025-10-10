public class Rectangle extends Shape{

    private double sideA;
    private double sideB;

    public Rectangle(String name, String color, double sideA, double sideB){
        super(name,color);
        this.sideA = sideA;
        this.sideB = sideB;
    }

    public double getSideA(){
        return sideA;
    }

    public double getSideB(){
        return sideB;
    }

    @Override
    public String getInfo(){
        return String.format("My color is %s and My color is %s , My side A is %f and My side B is %f", getName(),getColor(),sideA,sideB);
    }
}
