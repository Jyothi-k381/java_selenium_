package Abstraction1;
interface Milk
{
   void buy();
}
class Nandini implements Milk
{
  public void buy()
 {
  System.out.println("Fresh and Pure");
 }
}
class Amul implements Milk
{
 public void buy()
 {
  System.out.println("Taaza Milky Milk");
 }
}
class Dairy
{
static void sell(Milk m)
{
   m.buy();
}
}
class Milky
{
public static void main(String[] args)
{
   Nandini n=new Nandini();
   Amul a=new Amul();
  
   Dairy.sell(n);
   Dairy.sell(a);

}
}