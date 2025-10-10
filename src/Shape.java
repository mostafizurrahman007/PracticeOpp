public class Shape {
    private String name;
    private String color;

    public Shape(String name, String color){
        this.name = name;
        this.color = color;
    }

    public String getName(){
        return name;
    }

    public  String getColor(){
        return color;
    }

    public String getInfo(){
        return String.format("My color is: %s and My color is %s", name,color);
    }
}