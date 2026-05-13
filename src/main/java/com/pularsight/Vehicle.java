package com.pularsight;

//yippie
public class Vehicle extends Asset {

    private static final int CURRENT_YEAR = 2026;

    private String makeModel;
    private int    year;
    private int    odometer;

    // Constructor
    public Vehicle(String description, String dateAcquired, double originalCost,
                   String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year      = year;
        this.odometer  = odometer;
    }

    // Getters
    public String getMakeModel() { return makeModel; }
    public int    getYear()      { return year; }
    public int    getOdometer()  { return odometer; }

    // Setters
    public void setMakeModel(String makeModel) { this.makeModel = makeModel; }
    public void setYear(int year)              { this.year      = year; }
    public void setOdometer(int odometer)      { this.odometer  = odometer; }


    public int getAge() {
        return Math.max(0, CURRENT_YEAR - year);
    }

    @Override
    public double getValue() {
        int    age   = getAge();
        double cost  = getOriginalCost();
        double value;

        if (age <= 3) {
            // 3% reduction per year
            value = cost - (cost * 0.03 * age);
        } else if (age <= 6) {
            // 6% reduction per year
            value = cost - (cost * 0.06 * age);
        } else if (age <= 10) {
            // 8% reduction per year
            value = cost - (cost * 0.08 * age);
        } else {
            // Over 10 years old → flat $1,000
            value = 1000.00;
        }

        // High-mileage penalty: −25% if over 100,000 miles,
        // UNLESS the make/model includes "Honda" or "Toyota"
        if (odometer > 100_000) {
            String upper = makeModel.toUpperCase();
            boolean isReliable = upper.contains("HONDA") || upper.contains("TOYOTA");
            if (!isReliable) {
                value = value * 0.75;
            }
        }

        return value;
    }
}