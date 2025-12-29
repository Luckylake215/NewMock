package com.example.NewMock.model;

import lombok.*;
import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
public class ResponseDTO {


    private String rqUID;
    private String clientId;
    private String account;
    private String currency;
    private BigDecimal balance;
    private BigDecimal maxLimit;
}