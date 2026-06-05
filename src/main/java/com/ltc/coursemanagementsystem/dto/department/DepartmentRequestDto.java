package com.ltc.coursemanagementsystem.dto.department;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class DepartmentRequestDto {

    String name ;
}
