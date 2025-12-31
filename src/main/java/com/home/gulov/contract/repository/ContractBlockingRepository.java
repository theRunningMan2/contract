package com.home.gulov.contract.repository;

import com.home.gulov.contract.model.ContractBlocking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractBlockingRepository extends JpaRepository<ContractBlocking, Long> {
}
