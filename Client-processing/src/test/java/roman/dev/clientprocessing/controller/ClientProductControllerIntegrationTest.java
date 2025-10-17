package roman.dev.clientprocessing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductRequestDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;
import roman.dev.clientprocessing.service.ClientProductService;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Integration тесты для ClientProductController")
class ClientProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClientProductService clientProductService;

    private ClientProductRequestDTO requestDTO;
    private ClientProductResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new ClientProductRequestDTO();
        requestDTO.setClientId(1L);
        requestDTO.setProductId(1L);

        responseDTO = new ClientProductResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setClientId(1L);
        responseDTO.setProductId(1L);
        responseDTO.setOpenDate(LocalDateTime.now());
    }

    @Test
    @WithMockUser(roles = "MASTER")
    @DisplayName("POST /api/client-products - успешное создание продукта (MASTER)")
    void createClientProduct_Master_Success() throws Exception {
        when(clientProductService.createClientProduct(any())).thenReturn(responseDTO);

        mockMvc.perform(post("/api/client-products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.clientId").value(1))
                .andExpect(jsonPath("$.productId").value(1));
    }

    @Test
    @WithMockUser(roles = "GRAND_EMPLOYEE")
    @DisplayName("POST /api/client-products - запрет создания продукта (GRAND_EMPLOYEE)")
    void createClientProduct_GrandEmployee_Forbidden() throws Exception {
        mockMvc.perform(post("/api/client-products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "CURRENT_CLIENT")
    @DisplayName("POST /api/client-products - запрет создания продукта (CURRENT_CLIENT)")
    void createClientProduct_CurrentClient_Forbidden() throws Exception {
        mockMvc.perform(post("/api/client-products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "MASTER")
    @DisplayName("PUT /api/client-products/{id} - успешное обновление продукта (MASTER)")
    void updateClientProduct_Master_Success() throws Exception {
        when(clientProductService.updateClientProduct(anyLong(), any())).thenReturn(responseDTO);

        mockMvc.perform(put("/api/client-products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @WithMockUser(roles = "GRAND_EMPLOYEE")
    @DisplayName("PUT /api/client-products/{id} - успешное обновление продукта (GRAND_EMPLOYEE)")
    void updateClientProduct_GrandEmployee_Success() throws Exception {
        when(clientProductService.updateClientProduct(anyLong(), any())).thenReturn(responseDTO);

        mockMvc.perform(put("/api/client-products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @WithMockUser(roles = "CURRENT_CLIENT")
    @DisplayName("PUT /api/client-products/{id} - запрет обновления продукта (CURRENT_CLIENT)")
    void updateClientProduct_CurrentClient_Forbidden() throws Exception {
        mockMvc.perform(put("/api/client-products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "MASTER")
    @DisplayName("DELETE /api/client-products/{id} - успешное удаление продукта (MASTER)")
    void deleteClientProduct_Master_Success() throws Exception {
        mockMvc.perform(delete("/api/client-products/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "GRAND_EMPLOYEE")
    @DisplayName("DELETE /api/client-products/{id} - успешное удаление продукта (GRAND_EMPLOYEE)")
    void deleteClientProduct_GrandEmployee_Success() throws Exception {
        mockMvc.perform(delete("/api/client-products/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "CURRENT_CLIENT")
    @DisplayName("DELETE /api/client-products/{id} - запрет удаления продукта (CURRENT_CLIENT)")
    void deleteClientProduct_CurrentClient_Forbidden() throws Exception {
        mockMvc.perform(delete("/api/client-products/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "CURRENT_CLIENT")
    @DisplayName("GET /api/client-products - получение всех продуктов доступно всем")
    void getAllClientProducts_CurrentClient_Success() throws Exception {
        when(clientProductService.getAllClientProducts()).thenReturn(Collections.singletonList(responseDTO));

        mockMvc.perform(get("/api/client-products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    @WithMockUser(roles = "CURRENT_CLIENT")
    @DisplayName("GET /api/client-products/{id} - получение продукта по ID доступно всем")
    void getClientProductById_CurrentClient_Success() throws Exception {
        when(clientProductService.getClientProductById(anyLong())).thenReturn(responseDTO);

        mockMvc.perform(get("/api/client-products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("POST /api/client-products - без аутентификации возвращает 401")
    void createClientProduct_NoAuth_Unauthorized() throws Exception {
        mockMvc.perform(post("/api/client-products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isUnauthorized());
    }
}
