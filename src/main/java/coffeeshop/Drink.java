package coffeeshop;

// STEP 2 · Drink: a MenuItem that comes in a size, S, M or L.
//
// Open UML.md and find "Step 2 · Drink extends MenuItem".
// First change the class line below to:   public class Drink extends MenuItem {
// (It does not say "extends" yet, so this file still compiles while you work on Step 1.)
//
//   2 constants:     MEDIUM_UPCHARGE, LARGE_UPCHARGE   (public static final double)
//   1 private field: size
//   1 constructor:   Drink(String name, double price, char size). Its first line is super(name, price);
//   4 methods:       getSize(), and the overrides getPrice(), isDrink(), toString()
//
// Then drag check/coffeeshop/DrinkTest.java into src/test/java/coffeeshop/ and run it.
// Commit message (after Food is green too):  step 2: Drink and Food.

public class Drink extends MenuItem {
    public static final double MEDIUM_UPCHARGE = 0.50;
    public static final double LARGE_UPCHARGE = 1.00;

    private char size;

    // creates a drink and sets its size
    public Drink(String name, double price, char size) {
        super(name, price);

        char upper = Character.toUpperCase(size);

        if (upper == 'M' || upper == 'L') {
            this.size = upper;
        } else {
            this.size = 'S';
        }
    }

    // gives back the drink size
    public char getSize() {
        return size;
    }

    @Override
    // adds the extra charge for the selected size
    public double getPrice() {
        if (size == 'M') {
            return super.getPrice() + MEDIUM_UPCHARGE;
        }

        if (size == 'L') {
            return super.getPrice() + LARGE_UPCHARGE;
        }

        return super.getPrice();
    }

    @Override
    // identifies this item as a drink
    public boolean isDrink() {
        return true;
    }

    @Override
    // shows the name, size and price of the drink
    public String toString() {
        return getName() + " (" + size + ") - $"
                + String.format("%.2f", getPrice());
    }
}
