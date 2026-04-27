class EvenOdd
{
	void check(int x){
	if(x%2==0){
	System.out.println("Number is even ");
}
else{
	System.out.println("Number is odd ");
}
	// System.out.println("Bye Bye");
}
public static void main(String args[]){
	EvenOdd obj=new EvenOdd();
	obj.check(100);
}
}