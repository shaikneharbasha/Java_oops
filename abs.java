abstract class vehicle
   {
       abstract void start();
       void stop()
         {
            System.out.println(" it stopped");
         }
  }
  class car extends vehicle
     {
         void start()
         {
            System.out.println("its started");
          }
     }
  class Main
   {
       public static void main(String[] args)
         {
             vehicle v=new car();
               v.start();
               v.stop();
          }
  }
                