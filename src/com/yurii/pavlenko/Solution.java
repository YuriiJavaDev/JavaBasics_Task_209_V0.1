package com.yurii.pavlenko;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Astrology application utility.
 * Description: Identifies the day of the week for a specific historical birth date.
 */
public class Solution {

    public static void main(String[] args) {
        // Define the specific birth date: March 25, 1969
        // Parameters: year, month, dayOfMonth
        LocalDate userBirthDate = LocalDate.of(1969, 3, 25);

        // Extract the day of the week from the birth date
        DayOfWeek birthDayOfWeek = userBirthDate.getDayOfWeek();

        // Display the results to the console in English
        System.out.println("Birth Date: " + userBirthDate);
        System.out.println("Day of the Week: " + birthDayOfWeek);
    }
}