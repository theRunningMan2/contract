package com.home.gulov.contract.repository;

import java.math.BigDecimal;

public interface ContractDTO {
    Long getId();

    Integer getCommissionPercentage();

    BigDecimal getCommissionMinAmount();

    BigDecimal getCommissionAmount();
}
