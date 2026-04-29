package Abstraction1;
abstract class Grocery
{
   abstract void cooking();
}
class Rice extends Grocery 
{
   void cooking()
 {
  System.out.println("Rice for cooking");
 }
}
class Oil extends Grocery 
{
   void cooking()
 {
  System.out.println("Healthy calories healthy life");
 }
}
class Grains extends Grocery 
{
   void cooking()
 {
  System.out.println("Grains for strength");
 }
}
class Dmart
{
static void sell(Grocery g)
{
   g.cooking();
}
}
public class Consumer
{
public static void main(String[] args)
{
   Rice r=new Rice();
   Oil o=new Oil();
   Grains g= new Grains();
   Dmart.sell(r);
   Dmart.sell(o);
   Dmart.sell(g);

}
}