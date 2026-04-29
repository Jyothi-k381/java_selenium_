package Abstraction1;
interface Animal
{
   void sound();
}
class Cat implements Animal
{
 public void sound()
 {
  System.out.println("meow...meow");
 }
}
class Dog implements Animal
{
 public void sound()
 {
  System.out.println("bow...bow");
 }
}
class Snake implements Animal
{
 public void sound()
 {
  System.out.println("buss...buss");
 }
}
class Zoo
{
static void ansound(Animal a)
{
   a.sound();
}
}
class Mainclass
{
public static void main(String[] args)
{
   Cat c=new Cat();
   Dog d =new Dog();
   Snake s=new Snake();
   Zoo.ansound(c);
   Zoo.ansound(d);

}
}