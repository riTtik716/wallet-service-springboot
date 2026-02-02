package com.boot.wallet;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 1️⃣ CREATE WALLET TEST
     */
    @Test
    void createWallet_shouldReturnBalanceZero() throws Exception {

        mockMvc.perform(post("/api/wallets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(0));
    }

    /**
     * 2️⃣ DEPOSIT TEST
     */
    @Test
    void deposit_shouldIncreaseBalance() throws Exception {

        // Step 1: create wallet
        String createResponse = mockMvc.perform(post("/api/wallets"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String walletId = objectMapper.readTree(createResponse)
                .get("walletId")
                .asText();

        // Step 2: deposit 1000
        String depositJson = """
                {
                  "walletId": "%s",
                  "operationType": "DEPOSIT",
                  "amount": 1000
                }
                """.formatted(walletId);

        mockMvc.perform(post("/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(depositJson))
                .andExpect(status().isOk());

        // Step 3: get balance
        mockMvc.perform(get("/api/wallets/" + walletId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000));
    }

    /**
     * 3️⃣ INSUFFICIENT FUNDS TEST
     */
    @Test
    void withdraw_moreThanBalance_shouldFail() throws Exception {

        // create wallet
        String createResponse = mockMvc.perform(post("/api/wallets"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String walletId = objectMapper.readTree(createResponse)
                .get("walletId")
                .asText();

        // try withdraw more than balance
        String withdrawJson = """
                {
                  "walletId": "%s",
                  "operationType": "WITHDRAW",
                  "amount": 5000
                }
                """.formatted(walletId);

        mockMvc.perform(post("/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(withdrawJson))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("BUSINESS_ERROR"));
    }
}