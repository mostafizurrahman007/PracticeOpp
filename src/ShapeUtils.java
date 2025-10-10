import java.util.List;

public class ShapeUtils {

    public static List<Shape> filterArea (List<Shape> shapes, double minArea, double maxArea){
        return shapes.stream().filter(s -> ShapeCalculator.calculateArea(s) >= minArea && ShapeCalculator.calculateArea(s) <= maxArea).toList();
    }

    public static List<Shape> shapes (List<Shape> shapes, String infoPart){
        return shapes.stream().filter(s -> s.getInfo().contains(infoPart)).toList();
    }
}
