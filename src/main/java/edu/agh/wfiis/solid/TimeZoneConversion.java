package edu.agh.wfiis.solid;

import java.text.SimpleDateFormat;
import java.time.LocalTime;

public interface TimeZoneConversion {
    SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
    String conversion(LocalTime dateToConvert);
}
