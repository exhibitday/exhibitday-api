package com.exhibitday;

/**
 * The API could not be reached, or the answer did not arrive in time. After a change (create, update or delete),
 * check the record before sending it again: the change may have been made.
 */
public class ExhibitDayConnectionException extends ExhibitDayException {
    private static final long serialVersionUID = 1L;

    public ExhibitDayConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
