class Main
{
  public static void main(String[] args)
    {
           byte b=1;
       Parent p=new Parent(b);
    }
}
class Parent
{
   Parent(double a)
   {
System.out.println("m1");
    }
  
  Parent(int a)
  {
   System.out.println("m2");


  }
}

  