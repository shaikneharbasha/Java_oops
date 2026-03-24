class student
 {
     int rollno=123;
      String name="basha";
    student()
      {
       }
  }
 class child extends student
  {
       
      String name="nehar";
      int age=19;
     child()
      {
           
         System.out.println(rollno+" "+name+" "+name+" "+age);
      }
  }
  class Main
  {
     public static void main(String[] args)
      { 
           child c=new child();
            
      }
}
           
           
           
           
         
          