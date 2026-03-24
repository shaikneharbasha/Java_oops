class parent
 {
    String recipie="noodles";
    int rate=10;
    int quantity=5;
  void total_price()
   {
       int total=rate*quantity;
          System.out.println(recipie+" "+rate+" "+quantity);
         System.out.println(total);
    }
}
class child extends parent
  {
     void total()
     {
       System.out.println("child class");
      }
  }
class Main
{
public static void main(String[] args)
 {
    child c=new child();
    c.total();
    c.total_price();
 }
}
         