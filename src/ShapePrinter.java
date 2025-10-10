import java.util.List;
import java.util.Objects;

public class ShapePrinter {
    public static void printInfo(Shape shape) {
        Objects.requireNonNull(shape, "Shape must not be null");
        System.out.println("My info is " + shape.getInfo());
        try {
            System.out.printf("Area is %f", ShapeCalculator.calculateArea(shape));
        } catch (Exception e) {
            System.out.println("Area Calculator is not worked" +e.getMessage());
            e.printStackTrace();
        }
    }

    public static void printInfo(List<Shape> shapeList){
        Objects.requireNonNull(shapeList, "shapeList must not be null");
        shapeList.forEach(ShapePrinter::printInfo);
//        shapeList.forEach(shape -> {
//            printInfo(shape);
//            System.out.println("---------------------------");
//        });
    }
}
