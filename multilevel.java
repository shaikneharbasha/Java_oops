class grand_mother
 {
    void grand()
     {
   
     System.out.println("grandmother");
    }
}
class parent extends grand_mother
 {
    void parent()
     {
   
     System.out.println("parent");
    }
 }

class child extends parent
  {
    void child()
       {
       System.out.println("child class");
        }
      
  }


class mini_child extends child
 {
     void mini_child()
      {
   
     System.out.println("mini child");
    }
}

class Main
{
public static void main(String[] args)
 {
    mini_child c=new mini_child();
      c.parent();
      c.mini_child();
      c.grand();
      c.child();
       
 }
}