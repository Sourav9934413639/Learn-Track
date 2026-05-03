package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    public static void validateString(String input)
            throws InvalidInputException {

        if(input == null || input.trim().isEmpty())
            throw new InvalidInputException("Invalid input");
    }
}