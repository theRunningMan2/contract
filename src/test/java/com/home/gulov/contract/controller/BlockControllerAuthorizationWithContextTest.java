package com.home.gulov.contract.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/*
@WebMvcTest(BlockController.class)
@Import(SecurityConfig.class)
*/
@SpringBootTest
class BlockControllerAuthorizationWithContextTest {

    private static final String REQUEST = "{\n" +
            "  \"requestId\": 1,\n" +
            "  \"requestDate\": \"2024-12-12\",\n" +
            "  \"clientId\": \"1\",\n" +
            "  \"clientINN\": \"1234567\",\n" +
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

/*
    @Mock
    ContractBlockingService service;

    @Mock
    Function<Request, RequestBlock> requestMapper;

    @InjectMocks
    BlockController controller;
*/

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

/*
    @Autowired
    private MockMvc mockMvc;
*/

    @Test
//    @WithAnonymousUser
    void cannotPostContractBlockIfNotAuthorized() throws Exception {
        ResultActions mockMvc1 = mockMvc.perform(post("/api/v1/contract/block")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(REQUEST)
                        .with(csrf())
                );
        StatusResultMatchers statusResultMatchers = status();
        mockMvc1.andExpect(statusResultMatchers.is4xxClientError());

/*
        mockMvc.perform(post("/api/v1/contract/block")
                .contentType(MediaType.APPLICATION_JSON)
                .content(REQUEST)
                .with(csrf()))
                .andExpect(status().isForbidden());
*/
    }

    @Test
    @DisplayName("POST /contract/block возвращает HTTP-ответ со статусом 200 OK и списком заблокированных/разблокированных договоров")
    void contractBlocking() {
    }
}