package com.home.gulov.contract.service;

import org.springframework.stereotype.Component;

@Component("2")
public class UnblockingBlockingService implements ExternalBlockingService {
    @Override
    public void execute(RequestBlock request) {
        System.out.println("unblocking service");
    }
}
