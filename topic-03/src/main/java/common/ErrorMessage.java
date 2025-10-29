package common;

import java.util.Map;

public enum ErrorMessage {
    // Validation Errors
    INVALID_INPUT_TYPE("{field} has invalid type"),
    EMPTY_FIELD("{field} cannot be empty"),
    INVALID_NUMBER_FORMAT("{field} must be a number"),
    VALUE_BELOW_MINIMUM("{field} must be at least {min}"),
    REQUIRED_VALUE("{field} is {value}"),


    // Business Logic Errors
    ID_DUPLICATED("ID already exists! Please use another ID."),
    CONTENT_NOT_FOUND("{content} not found!"),
    PERMISSION_DENIED("You do not have permission to perform this action."),

    // System Errors
    INTERNAL_ERROR("An unexpected error occurred. Please try again later.");

    private final String message;

    ErrorMessage(String message) {
        this.message = "\nError: " + message;
    }

    public String getMessage() {
        return message;
    }

    public String getMessage(Map<String, String> values) {
        String formatted = message;
        if (values != null) {
            for (Map.Entry<String, String> entry : values.entrySet()) {
                formatted = formatted.replace("{" + entry.getKey() + "}", entry.getValue());
            }
        }
        return formatted;
    }
}
