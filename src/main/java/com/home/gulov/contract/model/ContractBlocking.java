package com.home.gulov.contract.model;

import com.home.gulov.contract.service.RequestBlock;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "CONTRACT_BLOCKING_BY_FINANCIAL_MONITORING")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ContractBlocking implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CONTRACT_ID")
    private Long contractId;

    @Column(name = "BLOCK_REASON")
    private String blockReason;

    @Enumerated(EnumType.STRING)
    @Column(name = "KIND", nullable = false)
    private RequestBlock.Kind kind;

    @Column(name = "COMMISSION_PERCENTAGE")
    private int commissionPercentage;

    @Column(name = "COMMISSION_MIN_AMOUNT", precision = 15, scale = 2)
    private BigDecimal commissionMinAmount;

    @Column(name = "COMMISSION_AMOUNT", precision = 15, scale = 2)
    private BigDecimal commissionAmount;
}
