class Addition{
 	int a,b,c;

 	void getData(int x,int y){
		a=x;
		b=y;
		System.out.println("a="+a+ " b="+b);
	}

	void sum(){
		c=a+b;
		System.out.println("sum is "+c);
	}

	public static void main(String a[]){
		Addition obj1=new Addition();
		obj1.getData(39,120);
 		obj1.sum();
	}	
}