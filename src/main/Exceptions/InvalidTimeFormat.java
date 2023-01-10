package main.Exceptions;

public class InvalidTimeFormat extends Throwable {
    public InvalidTimeFormat(String message) {
        super(message);
    }
}
