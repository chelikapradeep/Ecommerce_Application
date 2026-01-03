package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.DemoApplication;

@SpringBootTest(classes = DemoApplication.class)
@AutoConfigureMockMvc
class ItemControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void testGetItems() throws Exception {
        mvc.perform(get("/api/items"))
           .andExpect(status().isOk());
    }

    @Test
    void testCreateItem() throws Exception {

        String payload = """
        {
            "name": "Test Item",
            "description": "Demo",
            "price": 199,
            "stock": 10,
            "categoryIds": []
        }
        """;

        mvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(payload))
                .andExpect(status().isCreated());
    }
}
