class NumberOfDay{
	void read(int day){
	 
	switch(day){
	case 1:
	System.out.println("Monday");
	break;
	case 2:
	System.out.println("Tuesday");
	break;
	case 3:
	System.out.println("Wednsday");
	break;
	case 4:
	System.out.println("Thursday");
	break;
	case 5:
	System.out.println("Friday");
	break;
	case 6:
	System.out.println("Saturday");
	break;
	case 7:
	System.out.println("Sunday");
break;
	default:
	System.out.println("Error");
}
}
	public static void main(String a[]){
	NumberOfDay obj =new NumberOfDay();
	obj.read(2);
	
}
}