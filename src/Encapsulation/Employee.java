package Encapsulation;

public class Employee {
public static void main(String[] args) {
	Company c = new Company();
	c.setSal(50000.00);
	double x=c.getSal();
	System.out.println(x );
}
}
