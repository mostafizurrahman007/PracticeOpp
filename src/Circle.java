public class Circle extends Shape{

    private double radius;

    public Circle(String name, String color, double radius){
        super(name, color);
        this.radius= radius;
    }

    public double getRadius(){
        return radius;
    }

    @Override
    public String getInfo(){
        return String.format("My color is %s and My color is %s , My radius is %f", getName(),getColor(),radius);
    }
}
