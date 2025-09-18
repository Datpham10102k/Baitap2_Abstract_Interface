//[Bài tập] triển khai interface 'Colorable' cho các lớp hình học
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new Square(7);

        for (Shape shape : shapes) {
            System.out.println("Diện tích = " + shape.getArea());
            if (shape instanceof Colorable) {
                ((Colorable) shape).howToColor();
            }
            System.out.println("----------------------");
        }
    }
}