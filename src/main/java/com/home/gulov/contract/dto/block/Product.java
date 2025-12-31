package com.home.gulov.contract.dto.block;

import jakarta.validation.constraints.NotEmpty;

public record Product(

        String productType,

        @NotEmpty
        String productNumber,

        String productDate,

        String systemCode,

        String systemName,

        String clientId
) {
}