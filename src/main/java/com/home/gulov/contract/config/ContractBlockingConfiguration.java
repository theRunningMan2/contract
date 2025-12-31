package com.home.gulov.contract.config;

import com.home.gulov.contract.generated.dto.Block;
import com.home.gulov.contract.generated.dto.BlockProductsInner;
import com.home.gulov.contract.service.RequestBlock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class ContractBlockingConfiguration {
    @Bean
    public Function<Block, RequestBlock> requestMapper() {
        return (dto) -> {
            return RequestBlock.builder()
                    .clientId(dto.getClientId())
                    .clientInn(dto.getClientInn())
                    .type(RequestBlock.Type.of(dto.getRequestType().getValue()))
                    .kind(RequestBlock.Kind.of(dto.getTypeBlockLine().getValue()))
                    .blockReason(dto.getBlockReason())
                    .numbers(dto.getProducts()
                            .stream()
                            .map(BlockProductsInner::getProductNumber)
                            .collect(Collectors.toList()))
                    .build();
        };
    }

/*
    @Bean
    public Function<Request, RequestBlock> requestMapper() {
        return (dto) -> {
            return RequestBlock.builder()
                    .clientId(dto.clientId())
                    .clientInn(dto.clientInn())
                    .type(RequestBlock.Type.of(dto.requestType()))
                    .kind(RequestBlock.Kind.of(dto.typeBlockLine()))
                    .blockReason(dto.blockReason())
                    .numbers(dto.products()
                            .stream()
                            .map(Product::productNumber)
                            .collect(Collectors.toList()))
                    .build();
        };
    }
*/

/*
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Salary contracts blocking/unblocking Service API")
                        .version("1.0")
                        .description("Документация для микросервиса")
                        .contact(new Contact()
                                .name("Команда разработки")
                                .email("bagmsg@mail.ru")));
    }
*/
}
