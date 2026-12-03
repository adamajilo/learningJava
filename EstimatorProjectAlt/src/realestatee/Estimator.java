package realestatee;

/**
 * Stores the details of a house or condo and estimates its price.
 *
 * @author Chase Griffin
 * @author Abiola Adekola
 * @author Bishop-Adam Ajilogba
 */
public class Estimator {
    /** Dollars added for each square foot. */
    public static final int PRICE_PER_SQ_FT = 200;
    /** Dollars added for each bedroom. */
    public static final int BEDROOM_VALUE = 15000;
    /** Dollars added for each bathroom. */
    public static final int BATHROOM_VALUE = 10000;
    /** A condo costs 85% of a house with the same details. */
    public static final double CONDO_FACTOR = 0.85;

    private String name;
    private int bedrooms;
    private double bathrooms;
    private double squareFeet;
    private boolean isCondo;

    /**
     * Creates an unnamed 1 bedroom, 1 bathroom, 1000 square foot house.
     */
    public Estimator() {
        name = "Unnamed property";
        bedrooms = 1;
        bathrooms = 1;
        squareFeet = 1000;
        isCondo = false;
    }

    /**
     * Creates an Estimator with all the property details.
     *
     * @param name       the name or address of the property
     * @param bedrooms   the number of bedrooms
     * @param bathrooms  the number of bathrooms
     * @param squareFeet the size in square feet
     * @param isCondo    true for a condo, false for a house
     */
    public Estimator(String name, int bedrooms, double bathrooms,
            double squareFeet, boolean isCondo) {
        this.name = name;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.squareFeet = squareFeet;
        this.isCondo = isCondo;
    }

    /**
     * Returns the name or address of the property.
     *
     * @return the name of the property
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the number of bedrooms.
     *
     * @return the number of bedrooms
     */
    public int getBedrooms() {
        return bedrooms;
    }

    /**
     * Returns the number of bathrooms.
     *
     * @return the number of bathrooms
     */
    public double getBathrooms() {
        return bathrooms;
    }

    /**
     * Returns the size of the property in square feet.
     *
     * @return the size in square feet
     */
    public double getSquareFeet() {
        return squareFeet;
    }

    /**
     * Returns whether the property is a condo.
     *
     * @return true for a condo, false for a house
     */
    public boolean isCondo() {
        return isCondo;
    }

    /**
     * Sets the name or address of the property.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the number of bedrooms.
     *
     * @param bedrooms the new number of bedrooms
     */
    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    /**
     * Sets the number of bathrooms.
     *
     * @param bathrooms the new number of bathrooms
     */
    public void setBathrooms(double bathrooms) {
        this.bathrooms = bathrooms;
    }

    /**
     * Sets the size of the property in square feet.
     *
     * @param squareFeet the new size in square feet
     */
    public void setSquareFeet(double squareFeet) {
        this.squareFeet = squareFeet;
    }

    /**
     * Sets whether the property is a condo.
     *
     * @param isCondo true for a condo, false for a house
     */
    public void setCondo(boolean isCondo) {
        this.isCondo = isCondo;
    }

    /**
     * Estimates the price at $200 per square foot, $15,000 per bedroom
     * and $10,000 per bathroom, with condos 15% less.
     *
     * @return the estimated price in dollars
     */
    public int estimatePrice() {
        double price = squareFeet * PRICE_PER_SQ_FT;
        price += bedrooms * BEDROOM_VALUE;
        price += bathrooms * BATHROOM_VALUE;
        // condos cost less than houses
        if (isCondo) {
            price = price * CONDO_FACTOR;
        }
        return (int) Math.round(price);
    }

    /**
     * Returns the property details as a String, for example
     * "Maple St (3 bed / 2.5 bath / 1800.0 sq ft house)".
     *
     * @return the property details
     */
    @Override
    public String toString() {
        String type = isCondo ? "condo" : "house";
        return name + " (" + bedrooms + " bed / " + bathrooms + " bath / "
                + squareFeet + " sq ft " + type + ")";
    }
}