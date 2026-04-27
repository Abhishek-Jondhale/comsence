public class SwitchArea {

    void area(int x, int y) {
        System.out.println("Area of rectangle is " + (x * y));
    }
    void area(int x){
        System.out.println("Area of square is " + (x * x));
    }
    void area(double x){
        System.out.println("Area of circle is " + (3.14 * x * x));
    }
    public static void main(String[] args) {
        int choice = 2;
        int x = 5;
        int y = 7;
        switch (choice) {
            case 1:
                System.out.println("Area of rectangle is " + (x * y));
                break;
            case 2:
                System.out.println("Area of square is " + (x * x));
                break;
            case 3:
                System.out.println("Area of circle is " + (3.14 * x * x));
                break;
            default:
                System.out.println("WRONG choice");
        }
    }
}