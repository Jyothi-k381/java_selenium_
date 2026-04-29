package Abstraction1;
abstract class Cars
{
   abstract void buycar();
}
class Shift extends Cars 
{
   void buycar()
 {
  System.out.println("Swift Desire");
 }
}
class Alto extends Cars 
{
   void buycar()
 {
  System.out.println("Alto K10");
 }
}
class Nexon extends Cars 
{
   void buycar()
 {
  System.out.println("NEXON new edition");
 }
}
class Showroom
{
static void sales(Cars c)
{
   c.buycar();
}
}
class Costemer
{
public static void main(String[] args)
{
   Shift s=new Shift();
   Alto a=new Alto();
   Nexon n= new Nexon();
   Showroom.sales(s);
   Showroom.sales(a);
   Showroom.sales(n);

}
}