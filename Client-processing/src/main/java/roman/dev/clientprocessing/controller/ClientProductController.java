package roman.dev.clientprocessing.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductRequestDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;
import roman.dev.clientprocessing.service.ClientProductService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/client-products")
@RequiredArgsConstructor
public class ClientProductController {

    private final ClientProductService clientProductService;

    @PostMapping
    @PreAuthorize("hasRole('ROLE_MASTER')")
    @Operation(summary = "Создать новый клиентский продукт", description = "Создает новый клиентский продукт в системе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Клиентский продукт успешно создан"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещен"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<ClientProductResponseDTO> createClientProduct(@Valid @RequestBody ClientProductRequestDTO request) {
        ClientProductResponseDTO response = clientProductService.createClientProduct(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    @Operation(summary = "Получить все клиентские продукты", description = "Получает список всех клиентских продуктов")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клиентские продукты успешно получены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<List<ClientProductResponseDTO>> getAllClientProducts() {
        List<ClientProductResponseDTO> response = clientProductService.getAllClientProducts();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить клиентский продукт по ID", description = "Получает клиентский продукт по его идентификатору")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клиентский продукт успешно получен"),
            @ApiResponse(responseCode = "404", description = "Клиентский продукт не найден"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<ClientProductResponseDTO> getClientProductById(@PathVariable Long id) {
        ClientProductResponseDTO response = clientProductService.getClientProductById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/client/{clientId}")
    @Operation(summary = "Получить клиентские продукты по ID клиента", description = "Получает все клиентские продукты для конкретного идентификатора клиента")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клиентские продукты успешно получены"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<List<ClientProductResponseDTO>> getClientProductsByClientId(@PathVariable Long clientId) {
        List<ClientProductResponseDTO> response = clientProductService.getClientProductsByClientId(clientId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MASTER', 'ROLE_GRAND_EMPLOYEE')")
    @Operation(summary = "Обновить клиентский продукт", description = "Обновляет существующий клиентский продукт по его ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клиентский продукт успешно обновлен"),
            @ApiResponse(responseCode = "404", description = "Клиентский продукт не найден"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещен"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<ClientProductResponseDTO> updateClientProduct(@PathVariable Long id, @Valid @RequestBody ClientProductRequestDTO request) {
        ClientProductResponseDTO response = clientProductService.updateClientProduct(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MASTER', 'ROLE_GRAND_EMPLOYEE')")
    @Operation(summary = "Удалить клиентский продукт", description = "Удаляет клиентский продукт по его ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Клиентский продукт успешно удален"),
            @ApiResponse(responseCode = "404", description = "Клиентский продукт не найден"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещен"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<Void> deleteClientProduct(@PathVariable Long id) {
        clientProductService.deleteClientProduct(id);
        return ResponseEntity.noContent().build();
    }
}