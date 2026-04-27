public class Second  {
    int a,b,c;

    Second(){
        System.out.println("... Default Constructor ...");
        a=10;
        b=20;
    }
    Second(int x, int y){
        System.out.println("... Parameterized Constructor ...");
        a=x;
        b=y;
    }
    void sum(){
        c=a+b;
        System.out.println("Sum = "+c);
    }
    public static void main(String[] args) {
        Second obj=new Second(0, 0);
        obj.sum();
        Second obj1=new Second(100, 29);
        obj1.sum();
        Second obj2=new Second(1, 12);
        obj2.sum();

    }    
}
