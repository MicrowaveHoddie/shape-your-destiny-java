package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Choose a shape:");
      System.out.println("1. Circle");
      System.out.println("2. Rectangle");
      System.out.println("3. Square");
      System.out.println("4. Right Triangle");
      System.out.println("5. Isosceles Right Triangle");
      System.out.print("Enter choice (1-5): ");
      int choice = scanner.nextInt();

      shape shape = null;

      switch (choice) { // cases my beloved
          case 1:
              System.out.print("Enter radius: ");
              double radius = scanner.nextDouble();
              shape = new circle(radius);
              break;
          case 2:
              System.out.print("Enter width: ");
              double width = scanner.nextDouble();
              System.out.print("Enter height: ");
              double height = scanner.nextDouble();
              shape = new rectangle(width, height);
              break;
          case 3:
              System.out.print("Enter side length: ");
              double side = scanner.nextDouble();
              shape = new square(side);
              break;
          case 4:
              System.out.print("Enter base: ");
              double base = scanner.nextDouble();
              System.out.print("Enter height: ");
              double triHeight = scanner.nextDouble();
              shape = new rightTriangle(base, triHeight);
              break;
          case 5:
              System.out.print("Enter leg length: ");
              double leg = scanner.nextDouble();
              shape = new isoTriangle(leg);
              break;
          default:
              System.out.println("Invalid choice.");
              System.exit(0);
      }


      System.out.println("\n==== " + shape.getClass().getSimpleName() + " ====");
      System.out.printf("Area: %.2f%n", shape.getArea());
      System.out.printf("Perimeter: %.2f%n", shape.getPerimeter());

      if (shape instanceof polygon) {
          polygon p = (polygon) shape;
          System.out.println("Number of sides: " + p.numberOfSides());
      } else {
          System.out.println("This shape does not have straight sides.");
      }

      scanner.close();
  }
}
