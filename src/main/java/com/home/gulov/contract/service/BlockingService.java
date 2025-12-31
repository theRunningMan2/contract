package com.home.gulov.contract.service;

import com.home.gulov.contract.model.ContractBlocking;
import com.home.gulov.contract.repository.ContractBlockingRepository;
import com.home.gulov.contract.repository.ContractDTO;
import com.home.gulov.contract.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("1")
public class BlockingService implements ExternalBlockingService {
    @Autowired
    private ContractRepository contractRepository;

    @Autowired
    private ContractBlockingRepository contractBlockingRepository;

    @Override
    public void execute(RequestBlock request) {
        List<ContractDTO> contracts = contractRepository.findByProductNumbers(request.clientInn(), request.numbers());
        if (contracts.isEmpty()) {
            throw new IllegalArgumentException("Данные договоров не найдены");
        }
        contractBlockingRepository.saveAll(createContractBlockingList(contracts, request));
    }

    private List<ContractBlocking> createContractBlockingList(List<ContractDTO> contracts, RequestBlock requestBlock) {
        return contracts.stream()
                .map(contract -> {
                    return ContractBlocking
                            .builder()
                            .contractId(contract.getId())
                            .commissionPercentage(contract.getCommissionPercentage())
                            .commissionMinAmount(contract.getCommissionMinAmount())
                            .commissionAmount(contract.getCommissionAmount())
                            .blockReason(requestBlock.blockReason())
                            .kind(requestBlock.kind())
                            .build();
                })
                .toList();
    }

}
