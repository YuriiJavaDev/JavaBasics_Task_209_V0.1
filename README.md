# Astrology App: Birth Day Finder (JavaBasics_Task_209_V0.1)

## 📖 Description
This project focuses on extracting chronological properties from a specific date. By initializing a `LocalDate` object for a given birth date (March 25, 1969), the application retrieves the corresponding day of the week. This is a fundamental feature for applications providing astrological insights, historical context, or scheduling.

## 📋 Requirements Compliance
- **Date Initialization**: Uses `LocalDate.of(1969, 3, 25)` to set the target date.
- **Property Extraction**: Utilizes the `getDayOfWeek()` method to identify the weekday.
- **Type Safety**: Uses the `DayOfWeek` enum provided by the `java.time` package.
- **Goal**: Master the retrieval of calendar-specific properties in Java.

## 🚀 Architectural Stack
- Java 8+ (java.time.LocalDate and java.time.DayOfWeek)

## 🏗️ Implementation Details
The `getDayOfWeek()` method returns an instance of the `DayOfWeek` enum. When printed directly, it displays the name of the day in uppercase (e.g., "SATURDAY"). This ensures international standard compliance and removes the need for manual calculations.

## 📋 Expected result
```text
Birth Date: 1969-03-25
Day of the Week: TUESDAY
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class Solution {

    public static void main(String[] args) {

        LocalDate userBirthDate = LocalDate.of(1969, 3, 25);
        DayOfWeek birthDayOfWeek = userBirthDate.getDayOfWeek();

        System.out.println("Birth Date: " + userBirthDate);
        System.out.println("Day of the Week: " + birthDayOfWeek);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
