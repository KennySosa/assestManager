package com.pularsight;


/**
 * Represents a house asset. Extends Asset with address, condition,
 * square footage, and lot size. Value is overridden based on condition
 * and square footage plus a lot-size bonus.
 *
 * Condition codes:
 *   1 - Excellent : $180.00 / sq ft
 *   2 - Good      : $130.00 / sq ft
 *   3 - Fair      :  $90.00 / sq ft
 *   4 - Poor      :  $80.00 / sq ft
 *
 * Plus $0.25 per sq ft of lot size.
 */
public class House extends Asset {

    public static final int EXCELLENT = 1;
    public static final int GOOD      = 2;
    public static final int FAIR      = 3;
    public static final int POOR      = 4;

    private String address;
    private int    condition;   // 1–4
    private int    squareFoot;
    private int    lotSize;

    // Constructor
    public House(String description, String dateAcquired, double originalCost,
                 String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address    = address;
        this.condition  = condition;
        this.squareFoot = squareFoot;
        this.lotSize    = lotSize;
    }

    // Getters
    public String getAddress()    { return address; }
    public int    getCondition()  { return condition; }
    public int    getSquareFoot() { return squareFoot; }
    public int    getLotSize()    { return lotSize; }

    // Setters
    public void setAddress(String address)    { this.address    = address; }
    public void setCondition(int condition)   { this.condition  = condition; }
    public void setSquareFoot(int squareFoot) { this.squareFoot = squareFoot; }
    public void setLotSize(int lotSize)       { this.lotSize    = lotSize; }

    /** Returns a readable label for the condition code. */
    public String getConditionLabel() {
        switch (condition) {
            case EXCELLENT: return "Excellent";
            case GOOD:      return "Good";
            case FAIR:      return "Fair";
            case POOR:      return "Poor";
            default:        return "Unknown";
        }
    }

    /**
     * Calculates current value:
     *   (rate per sq ft based on condition × squareFoot) + (0.25 × lotSize)
     */
    @Override
    public double getValue() {
        double ratePerSqFt;
        switch (condition) {
            case EXCELLENT: ratePerSqFt = 180.00; break;
            case GOOD:      ratePerSqFt = 130.00; break;
            case FAIR:      ratePerSqFt =  90.00; break;
            case POOR:      ratePerSqFt =  80.00; break;
            default:
                throw new IllegalStateException("Invalid condition code: " + condition);
        }
        return (ratePerSqFt * squareFoot) + (0.25 * lotSize);
    }
}