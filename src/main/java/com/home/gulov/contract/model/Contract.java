package com.home.gulov.contract.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "CONTRACT")
@NoArgsConstructor
@Getter
@Setter
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NUMBER")
    private String number;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ORGANIZATION_ID")
    private Organization organization;

    @Column(name = "COMMISSION_PERCENTAGE")
    private Integer commissionPercentage;

    @Column(name = "COMMISSION_MIN_AMOUNT", precision = 15, scale = 2)
    private BigDecimal commissionMinAmount;

    @Column(name = "COMMISSION_AMOUNT", precision = 15, scale = 2)
    private BigDecimal commissionAmount;

}
