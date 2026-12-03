//Abiola Adekola, Chase Griffin, and Bishop-Adam Ajilogba
package realestate;

public class Estimator {
    private String propertyName;
    private int bedrooms;
    private int bathrooms;
    private double squareFeet;
    private String propertyType;

    public Estimator() {
        this.propertyName = "Unnamed Property";
        this.bedrooms = 1;
        this.bathrooms = 1;
        this.squareFeet = 500.0;
        this.propertyType = "condo";
    }

    public Estimator(String propertyName, int bedrooms, int bathrooms, double squareFeet, String propertyType) {
        this.propertyName = propertyName;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.squareFeet = squareFeet;
        this.propertyType = propertyType;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public double getSquareFeet() {
        return squareFeet;
    }

    public void setSquareFeet(double squareFeet) {
        this.squareFeet = squareFeet;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    /**
     * Estimates real estate value using a straightforward, realistic model:
     * - Base rate per sq. ft. ($180 for houses, $160 for condos)
     * - Bedroom value ($15,000 per bedroom)
     * - Bathroom value ($10,000 per bathroom)
     */
    public int estimatePrice() {
        double ratePerSqFt = "house".equalsIgnoreCase(propertyType) ? 180.0 : 160.0;
        double baseValue = squareFeet * ratePerSqFt;
        double bedroomBonus = bedrooms * 15000.0;
        double bathroomBonus = bathrooms * 10000.0;

        double total = baseValue + bedroomBonus + bathroomBonus;
        return (int) Math.round(total);
    }
}