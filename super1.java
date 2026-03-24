class Main
 {
   public static void main(String[] args)
    {
       child c1=new child();
       c1.m1();
    }
}
 class parent
  {
     int a;
   parent()
{   a=10;
}
  void m1()
  {
    System.out.println(a);
  }
    void m1(int a,int b)
  {
      System.out.println(a+" "+b);
 }
}
class child extends parent
 {
  child()
{
}
 void m1()
 {
  	super.m1(10,20);
        super.m1();
   System.out.println("child");
 }
}
