package com.logAnalyser.utils;

public class LogNormalizer {

    public static String normalize(String message){
        return message
                .replaceAll("\\d+","X")
                .replaceAll("\\s+"," ")
                .trim()
                .toLowerCase();
    }
}
