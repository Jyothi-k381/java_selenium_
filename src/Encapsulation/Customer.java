package Encapsulation;

class Customer {
	public static void main(String[] args) {
		SBI s = new SBI();
		s.setAcnt(5000);
		int x= s.getAcnt();
		System.out.println(x);
	}

}
