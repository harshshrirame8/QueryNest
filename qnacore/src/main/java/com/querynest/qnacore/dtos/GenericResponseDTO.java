package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
public class GenericResponseDTO implements Serializable {
    int statusCode;
    String message;
}
