package com.home.gulov.contract.controller;

import com.home.gulov.contract.config.SecurityConfig;
import com.home.gulov.contract.dto.block.Request;
import com.home.gulov.contract.repository.oauth.UserRepository;
import com.home.gulov.contract.service.BlockingService;
import com.home.gulov.contract.service.RequestBlock;
import com.home.gulov.contract.service.oauth.CustomUserDetailsService;
import com.home.gulov.contract.service.oauth.JwtService;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.function.Function;

@WebMvcTest(BlockController.class)
@Import(SecurityConfig.class)
@DisplayName("Тесты на регистрацию пользователя для выполнения запросов на блокировку договоров")
class BlockControllerAuthorizationWithoutContextTest {
    /* {ContractBlockingService.class, CustomUserDetailsService.class}*/
    private static final String REQUEST = "{\n" +
            "  \"requestId\": 1,\n" +
            "  \"requestDate\": \"2024-12-12\",\n" +
            "  \"clientId\": \"1\",\n" +
            "  \"clientInn\": \"1234567\",\n" +
            "  \"employeeName\": \"Иванов Иван Иванович\",\n" +
            "  \"employeePosition\": \"бухгалтер\",\n" +
            "  \"requestType\": 1,\n" +
            "  \"typeBlockLine\": 1,\n" +
            "  \"blockReason\": \"комментарий\",\n" +
            "  \"products\": [\n" +
            "    {\n" +
            "      \"productType\": \"Наименование продукта 1\",\n" +
            "      \"productNumber\": \"product_number_1\",\n" +
            "      \"productDate\": \"2024-12-20\",\n" +
            "      \"systemCode\": \"1234567890\",\n" +
            "      \"systemName\": \"WAY4\",\n" +
            "      \"clientId\": \"12345\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"productType\": \"Наименование продукта 2\",\n" +
            "      \"productNumber\": \"product_number_2\",\n" +
            "      \"productDate\": \"2024-12-21\",\n" +
            "      \"systemCode\": \"1234567890\",\n" +
            "      \"systemName\": \"WAY4\",\n" +
            "      \"clientId\": \"12345\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"accounts\": [\n" +
            "    {\n" +
            "      \"accountNumber\": \"account_number_1\",\n" +
            "      \"systemCode\": \"account_system_code_1\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"accountNumber\": \"account_number_2\",\n" +
            "      \"systemCode\": \"account_system_code_2\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"cards\": [\n" +
            "    {\n" +
            "      \"cardId\": \"card_id_1\",\n" +
            "      \"systemCode\": \"card_system_code_1\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"cardId\": \"card_id_2\",\n" +
            "      \"systemCode\": \"card_system_code_2\"\n" +
            "    }\n" +
            "  ]\n" +
            "}";

    private static final String PATH = "/api/v1/contract/block";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    @Autowired
    private BlockingService service;

    @MockitoBean
    private Function<Request, RequestBlock> requestMapper;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailsService userDetailsService;

    @MockitoBean
    private UserRepository repository;

/*
    @Test()
    @DisplayName("Пользователь прошел регистрацию и может выполнить запрос на блокировку")
    @WithMockUser
    void contractBlocking_whenUserRegistration_thenReturnAccessAllowed() throws Exception {
        ResultActions resultActions = doRequest();
        StatusResultMatchers status = status();
        resultActions.andExpect(status.isOk());

    }

    @Test
    @DisplayName("Пользователь не зарегистрирован и не может выполнить запрос на блокировку")
    @WithAnonymousUser
    void contractBlocking_whenAnonymousUser_thenReturnAccessDenied() throws Exception {
        ResultActions resultActions = doRequest();
        StatusResultMatchers status = status();
        resultActions.andExpect(status.isForbidden());
    }

    private ResultActions doRequest() throws Exception {
        return mockMvc.perform(post(PATH)
                .contentType(MediaType.APPLICATION_JSON)
                .content(REQUEST)
                .with(csrf())
        );
    }
*/

}