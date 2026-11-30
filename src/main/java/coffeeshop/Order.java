package coffeeshop;

import java.util.ArrayList;

// STEP 4 · Order: one customer's order.
//
// Open UML.md and find "Step 4 · Order". This is the biggest class. Build it one method at a
// time, and run the test after each one.
//   2 constants:      COUPON_CODE, COUPON_PERCENT   (public static final)
//   1 static field:   nextOrderNumber, starts at 1
//   3 private fields: orderNumber, items, discountPercent
//   1 constructor:    Order()
//   10 methods:       getOrderNumber(), addItem(), removeItem(), getItemCount(), isEmpty(),
//                     getSubtotal(), applyCoupon(), getDiscount(), getTotal(), toString()
//
// Then drag check/coffeeshop/OrderTest.java into src/test/java/coffeeshop/ and run it.
// Commit message:  step 4: Order.

public class Order {

    public static final String COUPON_CODE = "HORNET10";
    public static final int COUPON_PERCENT = 10;

    private static int nextOrderNumber = 1;

    private int orderNumber;
    private ArrayList<MenuItem> items;
    private int discountPercent;

    // starts a new empty order with its own number
    public Order() {
        orderNumber = nextOrderNumber;
        nextOrderNumber++;

        items = new ArrayList<MenuItem>();
        discountPercent = 0;
    }

    // gives back the order number
    public int getOrderNumber() {
        return orderNumber;
    }

    // adds an item to the order
    public void addItem(MenuItem item) {
        items.add(item);
    }

    // removes the selected item if its number is valid
    public boolean removeItem(int number) {
        if (number < 1 || number > items.size()) {
            return false;
        }

        items.remove(number - 1);
        return true;
    }

    // counts the items in the order
    public int getItemCount() {
        return items.size();
    }

    // checks whether the order has any items
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // adds up the price of every item
    public double getSubtotal() {
        double subtotal = 0.0;

        for (MenuItem item : items) {
            subtotal += item.getPrice();
        }

        return subtotal;
    }

    // checks the coupon code and applies the discount
    public boolean applyCoupon(String code) {
        if (code.trim().equalsIgnoreCase(COUPON_CODE)) {
            discountPercent = COUPON_PERCENT;
            return true;
        }

        return false;
    }

    // calculates how much money the coupon saves
    public double getDiscount() {
        return getSubtotal() * discountPercent / 100.0;
    }

    // calculates the total after the discount and tip
    public double getTotal(int tipPercent) {
        if (tipPercent < 0) {
            tipPercent = 0;
        }

        double discounted = getSubtotal() - getDiscount();

        return discounted + discounted * tipPercent / 100.0;
    }

    @Override
    // displays the order items, subtotal and discount
    public String toString() {
        String text = "Order #" + orderNumber + "\n";

        for (int i = 0; i < items.size(); i++) {
            text += "  " + (i + 1) + ". " + items.get(i) + "\n";
        }

        text += "  Subtotal: $"
                + String.format("%.2f", getSubtotal()) + "\n";

        if (discountPercent > 0) {
            text += "  Discount: -$"
                    + String.format("%.2f", getDiscount()) + "\n";
        }

        return text;
    }
}
