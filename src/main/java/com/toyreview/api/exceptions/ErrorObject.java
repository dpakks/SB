package com.toyreview.api.exceptions;

import com.toyreview.api.dto.ToyDto;
import lombok.Data;

import java.util.Date;

@Data
public class ErrorObject {
    private String message;
    private int statusCode;
    private Date timestamp;
}
