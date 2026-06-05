package com.ltc.coursemanagementsystem.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiResponseDto <T> {

    String message;

    T data ;

    /*
    message : Ugurla datalariniz yarandi
    data : [
    "id": 1,
    "name": " ",
    "description": "Proqramlashdirma dili"
    ]
     */
}
