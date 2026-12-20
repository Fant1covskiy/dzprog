import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("source.txt");
        Shape shape = new Shape();

        try (Scanner sc = new Scanner(file)) {
            sc.useLocale(Locale.US);
            sc.useDelimiter("[,\\s]+");

            while (sc.hasNextDouble()) {
                double x = sc.nextDouble();
                if (!sc.hasNextDouble()) {
                    throw new IllegalArgumentException("Incomplete coordinate pair in " + file.getPath());
                }
                double y = sc.nextDouble();

                Point point = new Point(x, y);
                shape.addPoint(point);
            }
        }

        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Average side: " + shape.getAverageSide());
        System.out.println("Longest side: " + shape.getLongestSide());
    }
}
