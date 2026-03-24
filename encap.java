class login
{
   private String username;
   private String password;
     
         public void setusername(String username)
         {
               this.username=username;
          }
          public void setpassword(String password)
            {
                this.password=password;
             }
         public void getusername()
           {
                 System.out.println(username);
            }
             public void getpassword()
           {
                 System.out.println(password);
            }
   }
  class Main
    {
        public static void main(String[] args)
          {
              login l=new login();
                   l.setusername("Nehar");
                   l.setpassword("123");
                   l.getusername();
                   l.getpassword();
          }
   } 
           