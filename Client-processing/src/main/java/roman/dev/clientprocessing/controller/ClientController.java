package roman.dev.clientprocessing.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import roman.dev.clientprocessing.DTO.ClientInfo.ClientInfoDTO;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationRequest;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationResponse;
import roman.dev.clientprocessing.service.ClientService;

import java.net.URI;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/register")
    @Operation(summary = "Register a new client and user", description = "Creates a new user and client in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Client and user successfully created"),
            @ApiResponse(responseCode = "403", description = "Client is in blacklist"),
            @ApiResponse(responseCode = "409", description = "Email already exists"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    public ResponseEntity<UserClientCreationResponse> register(@Valid @RequestBody UserClientCreationRequest request) {
        UserClientCreationResponse response = clientService.registerClient(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{clientId}")
                .buildAndExpand(response.getClientId())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }


    @GetMapping("/{clientId}")
    @Operation(summary = "Get client information", description = "Retrieves client information by client ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client information successfully retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid client ID format"),
            @ApiResponse(responseCode = "403", description = "Client is in blacklist"),
            @ApiResponse(responseCode = "404", description = "Client or user not found")
    })
    public ResponseEntity<ClientInfoDTO> getClientInfo(@PathVariable String clientId) {
        ClientInfoDTO clientInfo = clientService.getClientInfo(clientId);
        return ResponseEntity.ok(clientInfo);
    }
}