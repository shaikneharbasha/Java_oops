class Main
{
   public static void main(String[] args)
     {
        Parent p=new Parent();
        Parent p1=new Parent(10,"nehar");
        Parent p2=new Parent(10,20);
        Parent p3 =new Parent(10,"basha"); 
   
      }
}
 class Parent
{
  Parent()
   {
      System.out.println("method overloading");
    }
   Parent(int a,int b)
     {
       System.out.println("a="+a+"b="+b);
      }
       Parent(int a,String b)
   {
       System.out.println("a="+a+"b="+b);
      }
      
      Parent(String a,int b)
   {
       System.out.println("a="+a+"b="+b);
      }
}