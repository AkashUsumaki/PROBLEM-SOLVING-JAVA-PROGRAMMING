public class Q14_OverloadingInheritance {

    static class Shape {
        void draw() {
            System.out.println("Drawing a general shape");
        }
    }

    static class Circle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a circle");
        }
    }

    static class Square extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a square");
        }
    }

    static class Renderer {
        // These methods demonstrate overloading.
        void draw(Shape shape) {
            System.out.println("Overloaded draw(Shape)");
        }

        void draw(Circle circle) {
            System.out.println("Overloaded draw(Circle)");
        }

        void draw(Square square) {
            System.out.println("Overloaded draw(Square)");
        }
    }

    public static void main(String[] args) {
        Renderer renderer = new Renderer();

        Shape shape1 = new Circle();
        Shape shape2 = new Square();

        System.out.println("Overloading version:");
        // Both calls choose draw(Shape), because the variables are declared Shape.
        renderer.draw(shape1);
        renderer.draw(shape2);

        System.out.println("\nOverriding version:");
        // The actual object decides which overridden method runs.
        shape1.draw();
        shape2.draw();
    }
}
