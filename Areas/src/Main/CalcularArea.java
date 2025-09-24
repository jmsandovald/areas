package Main;

import java.util.Scanner;

import figure.Circle;
import figure.Rectangle;
import figure.Square;
import figure.Triangle;

public class CalcularArea {

    public static void main(String[] args) throws InterruptedException{
        try (Scanner scanner = new Scanner(System.in)) {
			int select;
			do{
			    System.out.println("Select the figure to calculate the area:"
			        + "\n1. Rectangle"
			        + "\n2. Square"
			        + "\n3. Triangle"
			        + "\n4. Circle"
			        + "\n5. Exit");
			    select = scanner.nextInt();

			    switch (select) {
			        case 1:
			            System.out.print("Enter the base of the Rectangle: ");
			            int baseRectangle = scanner.nextInt();
			            System.out.print("Enter the height of the Rectangle: ");
			            int heightRectangle = scanner.nextInt();
			            int areaRectangle = Rectangle.rectangleArea(baseRectangle, heightRectangle);
			            System.out.println("The area of the Rectangle is: " + areaRectangle);
			            Thread.sleep(2000);
			            break;

			        case 2:
			            System.out.print("Enter the side length of the Square: ");
			            int sideSquare = scanner.nextInt();
			            int areaSquare = Square.AreaSquare(sideSquare);
			            System.out.println("The area of the Square is: " + areaSquare);
			            Thread.sleep(2000);
			            break;

			        case 3:
			            System.out.print("Enter the base of the Triangle: ");
			            int baseTriangle = scanner.nextInt();
			            System.out.print("Enter the height of the Triangle: ");
			            int heightTriangle = scanner.nextInt();
			            double areaTriangle = Triangle.areaTriangle(baseTriangle, heightTriangle);
			            System.out.println("The area of the Triangle is: " + areaTriangle);
			            Thread.sleep(2000);
			            break;

			        case 4:
			            System.out.print("Enter the radius of the Circle: ");
			            double radiusCircle = scanner.nextDouble();
			            double areaCircle = Circle.areaCircle(radiusCircle);
			            System.out.println("The area of the Circle is: " + areaCircle);
			            Thread.sleep(2000);
			            break;

			        case 5:
			            System.out.println("Exiting the program. Goodbye!");
			            scanner.close();
			            return;

			        default:
			            System.out.println("Invalid option. Please select a number between 1 and 5.");
					try {
						Thread.sleep(3000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}

			    }
			}while(select != 5);
		}
    }
}
