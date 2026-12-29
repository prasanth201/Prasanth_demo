public class MyFirstpgm
{
   public void add(){
      System.out.println("Add Result = " + (10+5));
   }
   public void sub(){
       System.out.println("Sub Result = "+ (10-5));
   }
   public void mul(){
      System.out.println("Mul Result = "+ (10*5));
   }
   public void div(){
      System.out.println("Div Result = "+ (10/5));
   }
   public static void main(String[] args)
   {
   MyFirstpgm obj = new MyFirstpgm();
      obj.add();
      obj.sub();
      obj.mul();
      obj.div();
   }
}
