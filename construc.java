class Student
{
    int roll;
    String name;
     Student()
       {
          roll=101;
          name="nani";
        }
          Student(int roll,String name)
       {
         this.roll=roll;
          this.name=name;
        }

      

    String printDetails()
      {
               return roll+" "+name;
       }
  }
class Main
  {
      public static void main(String[] args)
           {
                 Student s=new Student();
                Student s2=new Student(121,"basha");
                  System.out.println(s2.printDetails());
                 String s1=s.printDetails();
                 System.out.println(s1);
             }
}