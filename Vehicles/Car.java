package Vehicles;

import java.util.Random;
import java.text.DecimalFormat;

/**
 * The {@code Car} class represents a car with a price, mileage, and sale status.
 * <p>
 * Each {@code Car} object stores information about its current price and mileage.
 * Cars cannot have negative price or mileage values—constructors and setter
 * methods will enforce this by throwing an {@link IllegalArgumentException}
 * when necessary.
 * </p>
 * <p>
 * By default, a {@code Car} is for sale when created.
 * </p>
 *
 * <h2>Example Usage:</h2>
 * <pre>{@code
 * Car car1 = new Car();                   // Creates a random car for sale
 * Car car2 = new Car(35000.00, 42000);    // Creates a car with given price and mileage
 *
 * System.out.println(car1.toString());    // Prints car details
 * car2.setPrice(29999.99);                // Updates the price
 * car2.setForSale(false);                 // Marks the car as not for sale
 * }</pre>
 *
 * @author Maverick Guinto
 * @version 1.1
 * @since 1.0
 */
public class Car {

    /** Indicates whether the car is currently for sale. */
    private boolean forSale;

    /** The current price of the car in U.S. dollars. */
    private double price;

    /** The current mileage of the car in miles. */
    private double mileage;

    /**
     * Constructs a new {@code Car} with a random price between
     * $5,000.00 and $100,000.00, and random mileage between
     * 0 and 150,000 miles. The car is for sale by default.
     */
    public Car() {
        forSale = true;
        Random r = new Random();
        price = (r.nextInt(9500000) + 500000) / 100.0;
        mileage = r.nextInt(150001);
    }

    /**
     * Constructs a new {@code Car} with the specified price and mileage.
     * <p>
     * Both {@code price} and {@code mileage} must be non-negative.
     * If either value is negative, an {@link IllegalArgumentException} is thrown.
     * </p>
     *
     * @param price   the price of the car in U.S. dollars.
     * @param mileage the mileage of the car in miles.
     * @throws IllegalArgumentException if {@code price < 0} or {@code mileage < 0}.
     */
    public Car(double price, double mileage) {
        if (price < 0 || mileage < 0) {
            throw new IllegalArgumentException("Price and mileage must be non-negative.");
        }
        this.price = price;
        this.mileage = mileage;
        this.forSale = true;
    }

    /**
     * Returns a string representation of this {@code Car} object in the format:
     * <pre>
     * Car(Price: $35,000.00, Mileage: 42,000 miles)
     * </pre>
     *
     * @return a formatted string representation of this car’s price and mileage.
     */
    @Override
    public String toString() {
        DecimalFormat decimalFormatObj = (DecimalFormat) DecimalFormat.getInstance();
        decimalFormatObj.setMinimumFractionDigits(2);
        decimalFormatObj.setMaximumFractionDigits(2);
        return "Car(Price: $" + decimalFormatObj.format(price) +
                ", Mileage: " + decimalFormatObj.format(mileage) + " miles)";
    }

    /**
     * Updates the car’s price.
     *
     * @param price the new price of the car in U.S. dollars.
     * @throws IllegalArgumentException if {@code price < 0}.
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    /**
     * Updates the car’s mileage.
     *
     * @param mileage the new mileage of the car in miles.
     * @throws IllegalArgumentException if {@code mileage < 0}.
     */
    public void setMileage(double mileage) {
        if (mileage < 0) {
            throw new IllegalArgumentException("Mileage cannot be negative.");
        }
        this.mileage = mileage;
    }

    /**
     * Updates the car’s sale status.
     *
     * @param forSale {@code true} if the car is for sale; {@code false} otherwise.
     */
    public void setForSale(boolean forSale) {
        this.forSale = forSale;
    }

    /**
     * Returns whether the car is currently for sale.
     *
     * @return {@code true} if the car is for sale, {@code false} otherwise.
     */
    public boolean isForSale() {
        return forSale;
    }

    /**
     * Returns the current price of the car.
     *
     * @return the price of the car in U.S. dollars.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the current mileage of the car.
     *
     * @return the mileage of the car in miles.
     */
    public double getMileage() {
        return mileage;
    }
}
