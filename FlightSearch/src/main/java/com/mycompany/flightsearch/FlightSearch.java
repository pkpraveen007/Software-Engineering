/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.flightsearch;

/**
 *
 * @author Praveenkumar
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

/**
 * FlightSearch validates flight search criteria based on 11 business rules.
 * Author: Praveen Kumar Chandrasekaran
 * Date: 18 Oct 2025
 */

public class FlightSearch {

    
    private String departure_date;
    private String departure_airport_code;
    private boolean emergency_row_seating;
    private String return_date;
    private String destination_airport_code;
    private String seating_class;
    private int adult_passenger_count;
    private int child_passenger_count;
    private int infant_passenger_count;

    // Valid reference data
    private static final List<String> VALID_AIRPORTS =
            Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
    private static final List<String> VALID_CLASSES =
            Arrays.asList("economy", "premium economy", "business", "first");

    /**
     * Validates all flight search parameters.
     * If all conditions are satisfied, assigns them to attributes and returns true.
     * Otherwise, returns false and does not change attributes.
     */
    public boolean runFlightSearch(String departure_date, String departure_airport_code, boolean emergency_row_seating,
                                   String return_date, String destination_airport_code, String seating_class,
                                   int adult_passenger_count, int child_passenger_count, int infant_passenger_count) {

        // 1. Total passengers 1–9
        int totalPassengers = adult_passenger_count + child_passenger_count + infant_passenger_count;
        if (totalPassengers < 1 || totalPassengers > 9)
            return false;

        // 9. Valid seating classes
        if (!VALID_CLASSES.contains(seating_class))
            return false;

        // 10. Only economy allows emergency rows
        if (emergency_row_seating && !seating_class.equals("economy"))
            return false;

        // 2. Children cannot sit in first class or emergency row
        if ((seating_class.equals("first") || emergency_row_seating) && child_passenger_count > 0)
            return false;

        // 3. Infants cannot sit in business class or emergency row
        if ((seating_class.equals("business") || emergency_row_seating) && infant_passenger_count > 0)
            return false;

        // 4. Up to two children per adult
        if (child_passenger_count > (adult_passenger_count * 2))
            return false;

        // 5. Only one infant per adult
        if (infant_passenger_count > adult_passenger_count)
            return false;

        // 11. Valid airports and not same
        if (!VALID_AIRPORTS.contains(departure_airport_code) ||
            !VALID_AIRPORTS.contains(destination_airport_code) ||
            departure_airport_code.equals(destination_airport_code))
            return false;

        // Validate dates (6,7,8)
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate depDate, retDate;

        try {
            depDate = LocalDate.parse(departure_date, dtf);
            retDate = LocalDate.parse(return_date, dtf);
        } catch (DateTimeParseException e) {
            return false; // 7. Invalid date format
        }

        // 6. Departure cannot be past
        if (depDate.isBefore(LocalDate.now()))
            return false;

        // 8. Return after departure
        if (retDate.isBefore(depDate))
            return false;

        this.departure_date = departure_date;
        this.departure_airport_code = departure_airport_code;
        this.emergency_row_seating = emergency_row_seating;
        this.return_date = return_date;
        this.destination_airport_code = destination_airport_code;
        this.seating_class = seating_class;
        this.adult_passenger_count = adult_passenger_count;
        this.child_passenger_count = child_passenger_count;
        this.infant_passenger_count = infant_passenger_count;

        return true;
    }

    
    public String getdeparture_date() { return departure_date; }
    public String getdeparture_airport_code() { return departure_airport_code; }
    public boolean isemergency_row_seating() { return emergency_row_seating; }
    public String getreturn_date() { return return_date; }
    public String getdestination_airport_code() { return destination_airport_code; }
    public String getseating_class() { return seating_class; }
    public int getadult_passenger_count() { return adult_passenger_count; }
    public int getchild_passenger_count() { return child_passenger_count; }
    public int getinfant_passenger_count() { return infant_passenger_count; }
}
