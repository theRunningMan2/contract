package com.home.gulov.contract.repository;

import com.home.gulov.contract.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {
    @Query(value =
            "SELECT c.id, c.commission_percentage, c.commission_min_amount, c.commission_amount " +
            "FROM contract c " +
            "JOIN organization o on c.organization_id = o.id " +
            "WHERE o.INN = :inn AND CONCAT(number, CAST(organization_id AS VARCHAR)) in :productNumbers", nativeQuery = true)
    List<ContractDTO> findByProductNumbers(@Param("inn") String inn, @Param("productNumbers") Iterable<String> productNumbers);
}
