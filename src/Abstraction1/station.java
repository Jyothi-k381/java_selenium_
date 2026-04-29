package Abstraction1;
interface Stationary
{
   void study();
}
class Pencil implements Stationary
{
  public void study()
 {
  System.out.println("for smooth and erasable");
 }
}
class Pen implements Stationary
{
  public void study()
 {
  System.out.println("for strong handwriting");
 }
}
class Bookcenter
{
static void sell(Stationary s)
{
   s.study();
}
}
class station
{
public static void main(String[] args)
{
   Pencil p=new Pencil();
   Pen a=new Pen();
    
	Bookcenter.sell(p);
	Bookcenter.sell(a);
   

}
}