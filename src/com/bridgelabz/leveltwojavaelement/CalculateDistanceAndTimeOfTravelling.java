//Eric Travels from Chennai to Bangalore via Vellore. From Chennai to Vellore distance is 156.6
// km and the time taken is 4 Hours and 4 Mins and from Vellore to Bangalore is 211.8 km and will
// take 4 Hours and 25 Mins. Compute the total distance and total time from Chennai to Bangalore

package com.bridgelabz.leveltwojavaelement;

public class CalculateDistanceAndTimeOfTravelling {
    public static void main(String[] args) {
        String fromCity = "Chennai";
        String viaCity = "Vellore";
        String toCity = "Bangalore";
        double distanceFromCityToViaCity = 156.6;
        int timeTakenFromCityToViaCity = 4*60+4;
        double distaceViaCityToToCity = 211.8;
        int timeTakenViaCityToToCity = 4*60+25;
        int totalTimeTaken = timeTakenFromCityToViaCity + timeTakenViaCityToToCity;
        double totalDistance = distanceFromCityToViaCity + distaceViaCityToToCity;
        System.out.println("Total distance from "+fromCity+" to "+toCity+" via "+viaCity+" is : "+totalDistance+" \n"+" and total distance is : "+totalTimeTaken);
    }
}
