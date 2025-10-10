public class ShapeCalculator {
    public static double calculateArea(Shape shape){
        if(shape instanceof Rectangle){
            Rectangle r = (Rectangle) shape;
            return r.getSideA() * r.getSideB();
        }
        if (shape instanceof Circle c){
            return c.getRadius() * c.getRadius();
        }
        throw new RuntimeException("Unsupported Shape");
    }
}
