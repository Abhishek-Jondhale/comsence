class GretestThree{
	void print(int a, int b,int c){
	if(a>=b && a>c){
	System.out.println("A is large number ");
}
else if(b>=c && b>=c){
	System.out.println("B is large number");
}
else{
	System.out.println("C is large number");
}
}
public static void main(String a[]){
	GretestThree obj= new GretestThree();
	
	obj.print(11,12,3);
}

}
