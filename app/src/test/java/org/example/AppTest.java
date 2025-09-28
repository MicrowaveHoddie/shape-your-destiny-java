package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  // You can write your unit tests here.
  @Test
  void appWorks() {
    assertEquals(true, true);
  }

  @Test
  void shapeWorks() {
    rectangle Rectangle = new rectangle(10,23);
    System.out.println("Area is " + Rectangle.getArea());
    System.out.println("Perimeter is " + Rectangle.getPerimeter());
  }

  @Test
  void shapeWorks1() {
      circle Circle = new circle(23);
      System.out.println("Area is " + Circle.getArea());
      System.out.println("Perimeter is " + Circle.getPerimeter());
  }

  @Test
  void shapeWorks2() {
      rightTriangle RightTriangle = new rightTriangle(23, 22);
      System.out.println("Area is " + RightTriangle.getArea());
      System.out.println("Perimeter is " + RightTriangle.getPerimeter());
  }

    @Test
    void shapeWorks3() {
        square Square = new square(20);
        System.out.println("Area is " + Square.getArea());
        System.out.println("Perimeter is " + Square.getPerimeter());
    }

    @Test
    void shapeWorks4() {
        isoTriangle IsoTriangle = new isoTriangle(22);
        System.out.println("Area is " + IsoTriangle.getArea());
        System.out.println("Perimeter is " + IsoTriangle.getPerimeter());
    }

}
