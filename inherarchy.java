class parent
 {
    String recipie="noodles";
    int rate=10;
    int quantity=5;
  void total_price()
   {
       int total=rate*quantity;
         System.out.println(total);
    }
}
class child1 extends parent
  {
     void sub1()
     {
       System.out.println("child1 class");
      }
  }
class child2 extends parent
  {
     void sub2()
     {
       System.out.println("child2 class");
      }
  }
class Main
{
public static void main(String[] args)
 {
    child1 c1=new child1();
    child2 c2=new child2();
      c2.sub2();
      c2.total_price();
      c1.sub1();
      c1.total_price();
      
 }
}