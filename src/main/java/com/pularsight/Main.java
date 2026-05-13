package com.pularsight;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ── Build the asset portfolio ────────────────────────────────────
        ArrayList<Asset> assets = new ArrayList<>();

        // Houses (at least 2: primary residence + vacation home)
        assets.add(new House(
                "My House",
                "06/15/2012",
                285_000.00,
                "742 Evergreen Terrace, Springfield, IL",
                House.GOOD,     // condition
                2_100,          // sq ft
                9_500           // lot size sq ft
        ));

        assets.add(new House(
                "My Vacation Home",
                "03/22/2019",
                195_000.00,
                "18 Lakeview Dr, Lake Geneva, WI",
                House.EXCELLENT,
                1_450,
                21_780          // half-acre lot
        ));

        // Vehicles (at least 2)
        assets.add(new Vehicle(
                "My Car",
                "09/01/2022",
                32_000.00,
                "Honda Civic",
                2022,
                67_400          // over 100k? No — and Honda anyway
        ));

        assets.add(new Vehicle(
                "Tom's Truck",
                "04/10/2016",
                45_000.00,
                "Ford F-150",
                2016,
                138_500         // over 100k, NOT Honda/Toyota → penalty applies
        ));

        assets.add(new Vehicle(
                "My Old Camry",
                "01/05/2010",
                22_000.00,
                "Toyota Camry",
                2009,
                211_000         // over 100k, but Toyota → NO penalty
        ));

        // ── Display the portfolio ────────────────────────────────────────
        System.out.println("=".repeat(62));
        System.out.println("          ASSET PORTFOLIO REPORT");
        System.out.println("=".repeat(62));

        double totalCost  = 0;
        double totalValue = 0;

        for (Asset asset : assets) {

            System.out.println("\nDescription  : " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.printf( "Amount Paid  : $%,.2f%n", asset.getOriginalCost());
            System.out.printf( "Current Value: $%,.2f%n", asset.getValue());

            // Use instanceof to detect the concrete type, then downcast
            if (asset instanceof House) {
                House house = (House) asset;
                System.out.println("Address      : " + house.getAddress());
                System.out.println("Condition    : " + house.getConditionLabel());
                System.out.printf( "Size         : %,d sq ft house / %,d sq ft lot%n",
                        house.getSquareFoot(), house.getLotSize());

            } else if (asset instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) asset;
                System.out.println("Vehicle      : " + vehicle.getYear()
                        + " " + vehicle.getMakeModel());
                System.out.printf( "Odometer     : %,d miles%n", vehicle.getOdometer());
                System.out.println("Age          : " + vehicle.getAge() + " years");
            }

            System.out.println("-".repeat(62));

            totalCost  += asset.getOriginalCost();
            totalValue += asset.getValue();
        }

        // ── Summary ──────────────────────────────────────────────────────
        double change        = totalValue - totalCost;
        double changePercent = (change / totalCost) * 100;

        System.out.println("\nPORTFOLIO SUMMARY");
        System.out.printf("  Total Original Cost  : $%,.2f%n", totalCost);
        System.out.printf("  Total Current Value  : $%,.2f%n", totalValue);
        System.out.printf("  Net Change           : %s$%,.2f  (%.1f%%)%n",
                change >= 0 ? "+" : "", change, changePercent);
        System.out.println("=".repeat(62));
    }
}