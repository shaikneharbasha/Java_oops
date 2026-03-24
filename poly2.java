class Main
 {
   public static void main(String[] args)
    {
       parent c1=new child();
       c1.m1();
      // c1.m3();
       c1.m7();
       c1.m2();
       c1.m4();
    }
}
 class parent
  {

  void m1()
  {
    System.out.println("parent");
  }

  void m2()
  {
    System.out.println("parent");
  }
  void m4()
  {
    System.out.println("parent");
  }
  void m7()
  {
    System.out.println("parent");
  }
}
class child extends parent
 {

 void m1()
 {

   System.out.println("child");
 }
 void m3()
 {

   System.out.println("child");
 }
 void m7()
 {

   System.out.println("child");
 }
}