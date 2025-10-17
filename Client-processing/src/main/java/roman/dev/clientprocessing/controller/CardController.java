package roman.dev.clientprocessing.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import roman.dev.clientprocessing.DTO.Card.CardCreateDTO;
import roman.dev.clientprocessing.service.CardService;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Card Management", description = "API for managing card creation requests")
public class CardController {

    private final CardService cardService;

    @Operation(summary = "Создать новую карту",
            description = "Создает новый запрос на получение карты, " +
                    "отправляя предоставленные данные в топик client_cards. " +
                    "Запрос обрабатывается асинхронно, и в ответ возвращаются отправленные данные карты."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Карта успешно создана",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CardCreateDTO.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content)
    })
    @PostMapping
    public ResponseEntity<CardCreateDTO> createCard(@RequestBody CardCreateDTO cardCreateDTO) {
        log.info("Received request to create card for accountId: {}", cardCreateDTO.getAccountId());
        CardCreateDTO response = cardService.createCardRequest(cardCreateDTO);
        log.info("Successfully processed card creation request for accountId: {}", cardCreateDTO.getAccountId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}