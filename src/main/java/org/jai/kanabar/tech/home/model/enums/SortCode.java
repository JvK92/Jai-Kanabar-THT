package org.jai.kanabar.tech.home.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.jai.kanabar.tech.home.model.dto.BankAccountResponse;

public enum SortCode {
    _10_10_10("10-10-10");

    private final String value;

    SortCode(String value) {
        this.value = value;
    }

    @JsonCreator
    public static SortCode fromValue(String value) {
        for (SortCode b : SortCode.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
