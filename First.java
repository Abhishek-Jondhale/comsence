class First 
{
	void check(int x){
	if(x<0){
	System.out.println("Nu,ber is negetive");
}
else{
	System.out.println("Number is positive");
}
	System.out.println("Bye Bye");
}
public static void main(String args[]){
	First obj=new First();
	obj.check(100);
}
}