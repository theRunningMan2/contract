package com.home.gulov.contract.dto.block;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Created by Gulov on 07.11.2025
 */
public record Request(

        Integer requestId, //

        LocalDate requestDate,

        @NotBlank
        String clientId,

        @NotBlank
        String clientInn,

        String employeeName,

        String employeePosition,

        // TODO вынести текстовки в отдельное хранилище
        @Min(value = 1, message = "Тип запроса на блокировку не может быть меньше 1")
        @Max(value = 2, message = "Тип запроса на блокировку не может быть больше 2")
        Integer requestType,

        @Min(value = 1, message = "Тип блокировки не может быть меньше 1")
        @Max(value = 3, message = "Тип блокировки не может быть больше трех")
        Integer typeBlockLine,

        @NotEmpty
        String blockReason,

        @NotEmpty(message = "Список продуктов не может быть пустым")
        List<Product> products,

        List<Account> accounts,

        List<Card> cards
) {
}