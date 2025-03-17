package com.sierra.log_cleansing_tool_backend.utility.error_handler;

public enum ErrorCode {

    // GENERAL 400X
    INVALID_DATE_FORMAT(4001, "Invalid date format"),
    UNIDENTIFIED_EXCEPTION(4002, "Unidentified exception"),
    MISSING_FIELDS(4003, "Invalid fields"),


    // HOME 500X
    HOME_UUID_IS_REQUIRED(5001, "uuid is required"),

    //LOG_FILTER 600X
    LOG_FILTER_ID_IS_REQUIRED(6001, "id is required"),
    LOG_FILTER_INVALID_ID(6002, "Invalid id"),
    LOG_FILTER_FILTER_TYPE_CODE_IS_REQUIRED(6003, "Filter type code is required"),
    LOG_FILTER_INVALID_FILTER_TYPE_CODE(6004, "Invalid filter type code"),
    LOG_FILTER_LOG_STRING_IS_REQUIRED(6005, "log String is required"),
    //LOG_FILTER_LOG_VALUE_IS_REQUIRED(6006, "Log value is required"),
    LOG_FILTER_INVALID(6007, "Invalid log filter"),
    LOG_FILTER_EXACT_LIKE_CODE_IS_REQUIRED(6008, "Exact like code is required"),
    LOG_FILTER_INVALID_EXACT_LIKE_CODE(6009, "Invalid exact like code"),
    LOG_FILTER_INCLUDE_EXCLUDE_CODE_IS_REQUIRED(6010, "Include exclude code is required"),
    LOG_FILTER_INVALID_INCLUDE_EXCLUDE_CODE(6011, "Invalid include exclude code"),

    //PROCESSING_LOGIC 700X
    PROCESSING_LOGIC_ID_IS_REQUIRED(7001, "id is required"),
    PROCESSING_LOGIC_INVALID_ID(7002, "invalid id"),
    PROCESSING_LOGIC_EXECUTION_NAME_IS_REQUIRED(7003, "Processing logic execution name is required"),
    PROCESSING_LOGIC_LOG_FILTER_NAME_IS_REQUIRED(7004, "Processing logic log filter name is required"),
    PROCESSING_LOGIC_EXECUTION_LOGIC_NAME_IS_REQUIRED(7005, "Processing logic execution logic name is required"),
    PROCESSING_LOGIC_EXECUTION_ID_IS_REQUIRED(7006, "Processing logic execution id is required"),
    PROCESSING_LOGIC_PROCESSING_TYPE_IS_REQUIRED(7007, "Processing logic processing type is required"),


    //USER REGISTRATION 800X
    USER_REGISTRATION_EMAIL_IS_REQUIRED(8001, "email is required"),
    USER_REGISTRATION_PASSWORD_IS_REQUIRED(8002, "password is required"),
    USER_REGISTRATION_EMAIL_IS_ALREADY_EXIST(8003, "Email already exists"),

    //USER LOGIN 900X
    USER_LOGIN_EMAIL_IS_REQUIRED(9001, "email is required"),
    USER_LOGIN_PASSWORD_IS_REQUIRED(9002, "password is required"),
    USER_LOGIN_INVALID_EMAIL_OR_PASSWORD(9003, "invalid email or password"),
    USER_NOT_AUTHENTICATED(9004, "User not authenticated"),
    USER_NOT_FOUND(9005, "User not found"),

    //SOURCE 1000X
    SOURCE_NAME_IS_REQUIRED(10001, "Name is required"),
    UNIQUE_IDENTIFIER_IS_REQUIRED(10002, "Unique identifier is required"),
    LOG_DELIMITER_IS_REQUIRED(10003, "Log delimiter is required"),
    STRING_DELIMITER_IS_REQUIRED(10004, "String delimiter is required"),
    SOURCE_ID_IS_REQUIRED(10005, "Source id is required"),

    //KEY REPLACE 1100X
    KEY_REPLACE_KEY_NAME_IS_REQUIRED(11001, "Key name is required"),
    KEY_REPLACE_KEY_REPLACE_BY_IS_REQUIRED(11002, "Key replace by is required"),
    KEY_REPLACE_DESTINATION_IS_REQUIRED(11003, "Destination is required"),
    KEY_REPLACE_INVALID_ID(11004, "Key replace invalid id"),
    KEY_REPLACE_INVALID_KEY_NAME(11005, "Key replace invalid key name"),

    //DESTINATION 1200X
    DESTINATION_INVALID_ID(12001, "Invalid id"),
    DESTINATION_ID_REQUIRED(12002, "Destination id required"),
    DESTINATION_NAME_REQUIRED(12003, "Name required"),
    DESTINATION_UNIQUE_FILE_NAME_REQUIRED(12004, "Unique file name required"),
    DESTINATION_EXECUTION_LOGIC_NAME_REQUIRED(12005, "Destination execution logic name required"),
    DESTINATION_SOURCE_NAME_REQUIRED(12006, "Destination source name required"),

    //EXECUTION LOGIC 1300X
    EXECUTION_LOGIC_INVALID_ID(13001, "Invalid id"),

    //DUPLICATE REMOVAL 1400X
    DUPLICATE_REMOVAL_INVALID_INDEX(14001, "Invalid index"),

    //PROCESSING TYPE 1500X
    PROCESSING_TYPE_CODE_REQUIRED(15001, "Processing type code is required"),

    //EXECUTION 1600X
    EXECUTION_NAME_REQUIRED(16001, "Execution name is required"),


    // NO ERRORs
    NO_ERROR(200, "Success");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

}
