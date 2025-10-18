/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import com.mycompany.flightsearch.FlightSearch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FlightSearchTest {

    private FlightSearch fs;
    private String today;
    private String future;
    private String future2;

    @BeforeEach
    void set_up() {
        fs = new FlightSearch();
        today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        future = LocalDate.now().plusDays(10).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        future2 = LocalDate.now().plusDays(20).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Test
    void test_all_valid_inputs() {
        boolean result = fs.runFlightSearch(today, "mel", false, future, "pvg", "economy", 2, 2, 1);
        assertTrue(result);
        assertEquals("mel", fs.getdeparture_airport_code());
        assertEquals("pvg", fs.getdestination_airport_code());
    }

    @Test void test_invalid_passenger_count() {
        assertFalse(fs.runFlightSearch(today, "mel", false, future, "pvg", "economy", 0, 0, 0));
    }

    @Test void test_children_in_emergency_row_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", true, future, "pvg", "economy", 1, 1, 0));
    }

    @Test void test_children_in_first_class_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", false, future, "pvg", "first", 1, 1, 0));
    }

    @Test void test_infant_in_emergency_row_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", true, future, "pvg", "economy", 1, 0, 1));
    }

    @Test void test_infant_in_business_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", false, future, "pvg", "business", 1, 0, 1));
    }

    @Test void test_too_manychildren_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", false, future, "pvg", "economy", 1, 3, 0));
    }

    @Test void test_too_many_infant_invalid() {
        assertFalse(fs.runFlightSearch(today, "mel", false, future, "pvg", "economy", 1, 0, 2));
    }

    @Test void test_past_departure_invalid() {
        String past = LocalDate.now().minusDays(2).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        assertFalse(fs.runFlightSearch(past, "mel", false, future, "pvg", "economy", 1, 0, 0));
    }

    @Test void test_invalid_date_format() {
        assertFalse(fs.runFlightSearch("31-12-2025", "mel", false, "01/01/2026", "pvg", "economy", 1, 0, 0));
    }

    @Test void test_return_before_departure_invalid() {
        String dep = LocalDate.now().plusDays(10).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String ret = LocalDate.now().plusDays(5).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        assertFalse(fs.runFlightSearch(dep, "mel", false, ret, "pvg", "economy", 1, 0, 0));
    }

    @Test void test_invalid_airports() {
        assertFalse(fs.runFlightSearch(today, "abc", false, future, "xyz", "economy", 1, 0, 0));
    }
    @Test
    void test_negative_child_count_invalid() {
    FlightSearch fs = new FlightSearch();
    boolean result = fs.runFlightSearch("10/11/2025", "mel", false,
            "20/11/2025", "pvg", "economy", 11, -1, -1);
    assertFalse(result);
    assertNull(fs.getdeparture_date()); 
    }

    @Test
    void test_negative_infant_count_invalid() {
    FlightSearch fs = new FlightSearch();
    boolean result = fs.runFlightSearch("10/11/2025", "mel", false,
            "20/11/2025", "pvg", "economy", 5, 2, -1);
    assertFalse(result);
    assertNull(fs.getdeparture_date()); 
    }

}
