package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GenericResponseDTO {
    int statusCode;
    String message;
}
