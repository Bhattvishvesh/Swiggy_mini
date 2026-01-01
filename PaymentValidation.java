package com.SwiggyOOP;

interface PaymentValidation {
	public void amount(double amount);
}

abstract class UPIPayment implements PaymentValidation {
	double amount;
@Override
	public void amount(double amount) {
		if (amount <= 0) {
			System.err.println("Payment Failed,Please Try Again!");
		} else {
			this.amount = amount;

		}
	}

}

abstract class CardPayment implements PaymentValidation {
	double amount;
	@Override
	public void amount(double amount) {
		if (amount <= 0) {
			System.err.println("Payment Failed,Please Try Again!");
		} else {
			this.amount = amount;
			
		}
	}
}
class PhonePe extends UPIPayment {
    @Override
    public void amount(double amount) {
        super.amount(amount);
        if (amount > 0) {
            System.out.println("Payment Successful via PhonePe: Rs." + amount);
        }
    }
}

class CreditCard extends CardPayment {
    @Override
    public void amount(double amount) {
        super.amount(amount);
        if (amount > 0) {
            System.out.println("Payment Successful via Credit Card: Rs." + amount);
        }
    }
}

