package Abstraction1;
interface Electronics
{
   void buythings();
}
class Phone implements Electronics
{
  public void buythings()
 {
  System.out.println("Vivo,Oppo,Samsung");
 }
}
class Laptop implements Electronics
{
  public void buythings()
 {
  System.out.println("Lenovo,Dell,HP");
 }
}
class Chroma
{
static void market(Electronics e)
{
   e.buythings();
}
}
class Elect
{
public static void main(String[] args)
{
   Phone p=new Phone();
   Laptop l=new Laptop();
    
	Chroma.market(p);
	Chroma.market(l);
   

}
}