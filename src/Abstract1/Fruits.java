package Abstract1;
abstract class Home
{
   abstract void apple();
   abstract void mango();
}
class Guest1 extends Home
{
    void apple()
    {
      System.out.println("apple juice");
    }
     void mango()
    {
      System.out.println("mango juice");
    }

}
class Guest2 extends Home
{
    void apple()
    {
      System.out.println("apple salad");
    }
     void mango()
    {
      System.out.println("mango pickle");
    }

}
class Fruits
{
   public static void main(String[] args)
   {
     Guest1 g1=new Guest1();
         g1.apple();
         g1.mango();
     Guest1 g2=new Guest1();
         g2.apple();
         g2.mango();    
 
   }
}