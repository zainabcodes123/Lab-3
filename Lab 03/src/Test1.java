public class Test1{
public static void main(String[] args){
FindMaxPro ob1=new FindMaxPro();
//byte method
byte b1=10;
byte b2=7;
System.out.println("Maximum number is:"+ob1.max(b1,b2));

//short method
short s1=10;
short s2=7;
System.out.println("Maximum number is:"+ob1.max(s1,s2));

//char method
System.out.println("Maximum number is:"+ob1.max('4','2'));

//float method
System.out.println("Maximum number is:"+ob1.max(5,2.9f));

//long method
System.out.println("Maximum number is:"+ob1.max(5900L,3000L));

//Iteger and char method
System.out.println("Maximum number is:"+ob1.max(5, 'c'));

//Nested method
System.out.println("Maximum number is:"+ob1.max(5,ob1.max(7,6)));

//double method
System.out.println("Maximum number is:"+ob1.max(59.0,76.8));


}
}