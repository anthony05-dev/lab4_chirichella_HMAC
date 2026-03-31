import java.util.ArrayList;
import java.util.List;

/** Project: Lab4
 * Purpose Details: Pizza Maker
 * Course: IST 242
 * Author: Anthony Chirichella
 * Date Developed: 3/31/26
 * Last Date Changed: 3/31/26
 * Rev: 4

 */
public class Pizza {

    private String size;
    private List<Topping> toppings;
    private double price;

    // constructor

    public Pizza(String size, List<Topping> toppings) {
        this.toppings = toppings;
        setSize(size);
        calculatePrice();
    }

    public Pizza() {
        toppings = new ArrayList<>();
    }

    public String getSize() {
        return size;
    }


    // sets size and base price

    public void setSize(String size) {
        if (size.equals("14 inch")) {
            this.size = size;
        } else if (size.equals("18 inch")) {
            this.size = size;
        } else {
            throw new IllegalArgumentException("Size must be '14 inch' or '18 inch'");
        }
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
        calculatePrice();
    }

   // adds toppings and updates price

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
        calculatePrice();
    }

    public double getPrice() {
        return price;
    }

    // price based on size and toppings

    private void calculatePrice() {
        double basePrice;

        if (size.equals("14 inch")) {
            basePrice = 10.0;
        } else {
            basePrice = 14.0;
        }

        int toppingCount = toppings.size();

    // first 2 toppings free
        int extraToppings = Math.max(0, toppingCount - 2);

        this.price = basePrice + extraToppings;
    }
}