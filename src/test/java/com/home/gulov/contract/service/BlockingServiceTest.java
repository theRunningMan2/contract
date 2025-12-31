package com.home.gulov.contract.service;

import com.home.gulov.contract.model.ContractBlocking;
import com.home.gulov.contract.repository.ContractBlockingRepository;
import com.home.gulov.contract.repository.ContractDTO;
import com.home.gulov.contract.repository.ContractRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlockingServiceTest {

    private static final String INN = "1234567";
    private static final List<String>[] PRODUCT_NUMBERS =
            new List[] {Arrays.asList("product_number_1", "product_number_2"), Arrays.asList("product_number_3", "product_number_4")};
    private static final String BLOCK_REASON1 = "причина блокировки 1";
    private static final String BLOCK_REASON2 = "причина блокировки 2";
    private static final String BLOCK_REASON3 = "причина блокировки 3";
    private static final String CLIENT_ID = "234";
    private static final Map<String, List<ContractDTO>> contractExpected = new HashMap<>(3) {{
        List<ContractDTO> expected = Arrays.asList(
                createContractDTO(1L, 10,  BigDecimal.valueOf(111.11), BigDecimal.valueOf(112.11)),
                createContractDTO(3L, 5,  BigDecimal.valueOf(311.11), BigDecimal.valueOf(311.11)));

        put(String.join("|", INN, PRODUCT_NUMBERS[0].getFirst()), expected);
        put(String.join("|", INN, PRODUCT_NUMBERS[0].getLast()), expected);
        put(String.join("|", INN, PRODUCT_NUMBERS[1].getLast()), Collections.emptyList());
    }};

    private record Expected(int times,
                            Long contractId,
                            Integer commissionPercentage,
                            String blockReason,
                            RequestBlock.Kind kind) {}

    private record Source(RequestBlock request, List<ContractDTO> contracts, List<Expected> expected) {}

    private static final RequestBlock request1 = new RequestBlock(PRODUCT_NUMBERS[0], INN, BLOCK_REASON1, "123", RequestBlock.Type.BLOCKING, RequestBlock.Kind.HARD);
    private static final RequestBlock request2 = new RequestBlock(PRODUCT_NUMBERS[0], INN, BLOCK_REASON2, "456", RequestBlock.Type.UNBLOCKING, RequestBlock.Kind.SOFT);
    private static final RequestBlock request3 = new RequestBlock(PRODUCT_NUMBERS[1], INN, BLOCK_REASON3, "456", RequestBlock.Type.UNBLOCKING, RequestBlock.Kind.SOFT);

    private static final List<ContractDTO> contracts1 = Arrays.asList(
            createContractDTO(1L, 10,  BigDecimal.valueOf(111.11), BigDecimal.valueOf(112.11)),
            createContractDTO(3L, 5,  BigDecimal.valueOf(311.11), BigDecimal.valueOf(311.11)));
    private static final List<ContractDTO> contracts2 = contracts1;
    private static final List<ContractDTO> contracts3 = Collections.emptyList();

    private static final List<Expected> expected1 = Arrays.asList(
            new Expected(1, 1L, 10, BLOCK_REASON1, RequestBlock.Kind.HARD),
            new Expected(1, 3L, 5, BLOCK_REASON1, RequestBlock.Kind.HARD));

    private static final List<Expected> expected2 = Arrays.asList(
            new Expected(1, 1L, 10, BLOCK_REASON2, RequestBlock.Kind.SOFT),
            new Expected(1, 3L, 5, BLOCK_REASON2, RequestBlock.Kind.SOFT));

    private static final Map<String, Source> sources;

    static {
        sources = new HashMap<>(3);
        sources.put("correct_1", new Source(request1, contracts1, expected1));
        sources.put("correct_2", new Source(request2, contracts1, expected2));
        //sources.put("uncorrected", new Source(request3, contracts3, null));
    }

    @Mock
    private ContractRepository contractRepository;

    @Mock
    private ContractBlockingRepository contractBlockingRepository;

    @InjectMocks
    private BlockingService service;

    private void mockContractRepository(RequestBlock request) {
        when(contractRepository.findByProductNumbers(eq(request.clientInn()), eq(request.numbers()))).thenAnswer(
                invocation -> {
                    String argument1 = invocation.getArgument(0);
                    List<String> argument2 = invocation.getArgument(1);
                    String key = String.join("|", argument1, argument2.getFirst());
                    return contractExpected.getOrDefault(key, Collections.<ContractDTO>emptyList());
                }
        );
    }

    @ParameterizedTest
    @MethodSource("provideTestContractBlockSave")
    void testContractBlockSave(RequestBlock request, List<ContractDTO> contracts, List<Expected> expected) {
        mockContractRepository(request);

        service.execute(request);

        ArgumentCaptor<List<ContractBlocking>> contractBlocking = ArgumentCaptor.forClass(List.class);
        verify(contractBlockingRepository, times(expected.getFirst().times())).saveAll(contractBlocking.capture());
        List<ContractBlocking> blocking = contractBlocking.getValue();
        assertBlocking(blocking.getFirst(), expected.getFirst());
        assertBlocking(blocking.getLast(), expected.getLast());
    }

    private void assertBlocking(ContractBlocking contractBlocking, Expected expected) {
        assertEquals(expected.contractId, contractBlocking.getContractId());
        assertEquals(expected.commissionPercentage, contractBlocking.getCommissionPercentage());
        assertEquals(expected.blockReason, contractBlocking.getBlockReason());
        assertEquals(expected.kind, contractBlocking.getKind());
    }

    static Stream<Arguments> provideTestContractBlockSave() {
        return Stream.of(
                Arguments.of(request1, contracts1, expected1),
                Arguments.of(request2, contracts1, expected2)
        );
    }

    static Stream<Arguments> provideTestEmptyContracts() {
        return Stream.of(
                Arguments.of(request3, contracts3, null)
        );
    }

    @ParameterizedTest()
    @MethodSource("provideTestEmptyContracts")
    void testEmptyContracts(RequestBlock request, List<ContractDTO> contracts, List<Expected> expected) {
        mockContractRepository(request);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> {
                    service.execute(request);
                }//,
//                expectedMessage
        );
    }

    private static ContractDTO createContractDTO(Long id,
                                          Integer commissionPercentage,
                                          BigDecimal commissionMinAmount,
                                          BigDecimal commissionAmount) {
        return new ContractDTO() {
            @Override
            public Long getId() {
                return id;
            }

            @Override
            public Integer getCommissionPercentage() {
                return commissionPercentage;
            }

            @Override
            public BigDecimal getCommissionMinAmount() {
                return commissionMinAmount;
            }

            @Override
            public BigDecimal getCommissionAmount() {
                return commissionAmount;
            }
        };
    }
}