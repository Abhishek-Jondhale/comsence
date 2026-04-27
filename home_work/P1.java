class P1{
void display(int a){
for(int line=1;line<=a;line++){
for(int star=1;star<=line;star++){
System.out.print("*");
}
System.out.println("");
}


}
public static void main(String k[]){
P1 obj=new P1();
obj.display(5);
}
}