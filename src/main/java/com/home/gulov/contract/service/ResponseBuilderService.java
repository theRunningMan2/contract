package com.home.gulov.contract.service;

import com.home.gulov.contract.generated.dto.Block;
import com.home.gulov.contract.generated.dto.BlockProductsInner;
import com.home.gulov.contract.generated.dto.Response;
import com.home.gulov.contract.generated.dto.ResponseProductsInner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ResponseBuilderService {

    public void execute(Block block, List<String> productNumbers) {
        Response response = new Response();
        response.setResponseId(UUID.randomUUID());
        response.setResponseDate(LocalDateTime.now());
        response.setClientId(block.getClientId());
        response.setRequestId(block.getRequestId());
        response.setProducts(getProducts(block.getProducts(), productNumbers));
    }

    private List<ResponseProductsInner> getProducts(List<BlockProductsInner> products, List<String> productNumbers) {
        return productNumbers.stream()
                .map(blocking -> {
                    ResponseProductsInner product = new ResponseProductsInner();
                    product.setProductNumber(blocking);
                    BlockProductsInner source = products.stream()
                                    .filter(p -> p.getProductNumber().equals(blocking))
                                    .findFirst().get();
                    product.setProductType(source.getProductType());
                    product.setProductDate(source.getProductDate());
                    product.setSystemCode(source.getSystemCode());
                    product.setBlockDate(LocalDateTime.now());
                    product.setBlockResult(ResponseProductsInner.BlockResultEnum.SUCCESS);
                    return product;
                })
                .toList();
    }
}
