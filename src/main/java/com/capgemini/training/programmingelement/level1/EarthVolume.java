package com.capgemini.training.programmingelement.level1;

public class EarthVolume {
    public static void main(String[] args) {
        double earthRadiusKm = 6378.0;
        double kilometersPerMile = 1.6;
        double pi = Math.PI;
        double fourThirds = 4.0 / 3.0;
        double earthRadiusMiles = earthRadiusKm / kilometersPerMile;
        double volumeCubicKm = fourThirds * pi * Math.pow(earthRadiusKm, 3);
        double volumeCubicMiles = fourThirds * pi * Math.pow(earthRadiusMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeCubicKm
                + " and cubic miles is " + volumeCubicMiles);
    }
}
