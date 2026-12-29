package com.exhibitday;

/** Base class for every error this library throws. */
public class ExhibitDayException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ExhibitDayException(String message) {
        super(message);
    }

    public ExhibitDayException(String message, Throwable cause) {
        super(message, cause);
    }
}
