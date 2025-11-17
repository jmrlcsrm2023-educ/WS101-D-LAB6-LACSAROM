package program5;

// #5 Create a program5.Rectangle class with length and width as fields and a
// method calculateArea(). Demonstrate creating and using object of this class

public class Rectangle {
    int width;
    int height;
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int calculateArea() {
        return width * height;
    }

}
