package com.logAnalyser;

import lombok.Data;

@Data
public class LogDto {

    private String serviceName;
    private String logLevel;
    private String message;
}
