package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.ZonedDateTime;

public interface ConvertableTimeZone {

    LocalTime convertFrom(ZonedDateTime currentZonedDateTime);
}
