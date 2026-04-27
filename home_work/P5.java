class P5{
void display(int a){
for(int line=a;line>1;line--){
for(int star=1;star<=line;star++){
System.out.print("*");
}
System.out.println("");
}


}
public static void main(String k[]){
P1 obj=new P1();
obj.display(7);
}
}