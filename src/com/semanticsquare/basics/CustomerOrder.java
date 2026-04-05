package com.semanticsquare.basics;

class CustomerOrder {
	static int orderNumber = 1000;
	static double price = 10.0;
	static double seniorDiscount = 2.0;
	int quantity = 1;
	boolean seniorCitizen;
	double orderAmount;

	void generateOrderBill() {
		orderNumber = orderNumber + 1;
		orderAmount = price * quantity;
		
		if (seniorCitizen) {
			orderAmount = orderAmount - seniorDiscount;
		}
	}
}
