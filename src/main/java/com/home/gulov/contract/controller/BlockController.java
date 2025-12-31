package com.home.gulov.contract.controller;

import com.home.gulov.contract.generated.BlockApi;
import com.home.gulov.contract.generated.dto.Block;
import com.home.gulov.contract.generated.dto.Response;
import com.home.gulov.contract.service.ExternalBlockingService;
import com.home.gulov.contract.service.RequestBlock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.function.Function;

@RestController
@RequestMapping("${application.endpoint.root}")
public class BlockController implements BlockApi {

    @Autowired
    private Map<String, ExternalBlockingService> services;

    @Autowired
    private Function<Block, RequestBlock> requestMapper;

    @Override
    public ResponseEntity<Response> contractBlock(Block block) {
        ExternalBlockingService service = services.get(String.valueOf(block.getRequestType().getValue()));
        service.execute(requestMapper.apply(block));
        return null;
    }

    /*
    @PostMapping()
//    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Response> contractBlocking(@Parameter(name = "Block", description = "", required = true) @Valid @RequestBody Block block) {
        ExternalBlockingService service = services.get(String.valueOf(block.getRequestType().getValue()));
        service.execute(requestMapper.apply(block));
        return null;
    }
*/
}
