package com.university.students.exception;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ErrorResponse {

    private String timestamp;
    private int statusCode;
    private String error;
    private String message;
    private String path;

    public ErrorResponse(int statusCode, String error, String message, String path) {
        this.timestamp  = LocalDateTime.now()
                          .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.statusCode = statusCode;
        this.error      = error;
        this.message    = message;
        this.path       = path;
    }

    public String getTimestamp()  { return timestamp; }
    public int getStatusCode()    { return statusCode; }
    public String getError()      { return error; }
    public String getMessage()    { return message; }
    public String getPath()       { return path; }
}
