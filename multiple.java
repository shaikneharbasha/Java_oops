interface dog
 {
     void sound();
  }
 interface cat
  {
     void eat();
   }
     class animal implements dog,cat
      {
         public void sound()
           {
              System.out.println("its barking");
            }
           public void eat()
           {
              System.out.println("its eating");
            }
      }
    class Main
      {
             public static void main (String[] args)
               {
                     animal a=new animal();
                            a.eat();
                            a.sound();
                 }
      }
        