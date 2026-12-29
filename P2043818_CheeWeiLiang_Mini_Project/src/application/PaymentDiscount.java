package application;

public class PaymentDiscount {
	Payment Payable(String type){
		if(type.equals("Student Card"))return new StudentCard();
        else if(type.equals("Passion Card"))return new PassionCardMember();
        else if(type.equals("Safra Card"))return new SafraCardMember();
        else return new NoneCard();	
	}

}



interface Payment{
	double pay(double amt);
	double discountpercent();
	double discountprice(double amt);
}

class NoneCard  implements Payment{
	double discount = 0.0;
	public double pay(double amt) {
		return (amt);
	}
	public double discountprice (double amt) {
		return (0);
	}
	
	public double discountpercent() {
		return discount;
	}
}

class StudentCard  implements Payment{
	double discount = 0.05;
	public double pay(double amt) {
		return (amt-amt*discount);
	}
	public double discountprice (double amt) {
		return (amt*discount);
	}
	
	public double discountpercent() {
		return discount*100;
	}
}

class PassionCardMember  implements Payment{
	double discount = 0.1;
	public double pay(double amt) {
		return (amt-amt*discount);
	}
	public double discountprice (double amt) {
		return (amt*discount);
	}
	public double discountpercent() {
		return discount*100;
	}
}

class SafraCardMember implements Payment{
	double discount = 0.2;
	public double pay(double amt) {
		return (amt-amt*discount);
	}
	public double discountprice (double amt) {
		return (amt*discount);
	}
	public double discountpercent() {
		return discount*100;
	}
}


