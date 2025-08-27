package com.shafayet.producer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public record Person(
        Integer id,
        String name,
        @JsonFormat(pattern = "yyyy-MM-dd")
        @JsonProperty(required = false)
        LocalDate dateOfBirth,
        @JsonProperty(required = false)
        Double balance,
        @JsonProperty(required = false)
        String address
                     ) {
}
