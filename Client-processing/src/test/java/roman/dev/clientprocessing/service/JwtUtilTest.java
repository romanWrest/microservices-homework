package roman.dev.clientprocessing.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import roman.dev.clientprocessing.Entity.enums.UserRole;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Unit тесты для JwtUtil")
class JwtUtilTest {

    private JwtUtil jwtUtil;
    private final String SECRET = "test-secret-key-for-jwt-must-be-at-least-256-bits-long-for-HS256-algorithm";
    private final Long EXPIRATION = 3600000L;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret", SECRET);
        ReflectionTestUtils.setField(jwtUtil, "expiration", EXPIRATION);
    }

    @Test
    @DisplayName("Генерация JWT токена")
    void generateToken_Success() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;

        String token = jwtUtil.generateToken(username, role);

        assertNotNull(token);
        assertFalse(token.isEmpty());
        assertTrue(token.split("\\.").length == 3);
    }

    @Test
    @DisplayName("Извлечение username из токена")
    void extractUsername_Success() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;
        String token = jwtUtil.generateToken(username, role);

        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(username, extractedUsername);
    }

    @Test
    @DisplayName("Извлечение роли из токена")
    void extractRole_Success() {
        String username = "testuser";
        UserRole role = UserRole.MASTER;
        String token = jwtUtil.generateToken(username, role);

        String extractedRole = jwtUtil.extractRole(token);

        assertEquals("ROLE_MASTER", extractedRole);
    }

    @Test
    @DisplayName("Извлечение даты истечения из токена")
    void extractExpiration_Success() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;
        String token = jwtUtil.generateToken(username, role);

        Date expiration = jwtUtil.extractExpiration(token);

        assertNotNull(expiration);
        assertTrue(expiration.after(new Date()));
    }

    @Test
    @DisplayName("Валидация корректного токена")
    void validateToken_Valid() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;
        String token = jwtUtil.generateToken(username, role);

        Boolean isValid = jwtUtil.validateToken(token, username);

        assertTrue(isValid);
    }

    @Test
    @DisplayName("Валидация токена с неверным username")
    void validateToken_WrongUsername() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;
        String token = jwtUtil.generateToken(username, role);

        Boolean isValid = jwtUtil.validateToken(token, "wronguser");

        assertFalse(isValid);
    }

    @Test
    @DisplayName("Генерация токена для разных ролей")
    void generateToken_DifferentRoles() {
        String username = "admin";

        String tokenMaster = jwtUtil.generateToken(username, UserRole.MASTER);
        String tokenEmployee = jwtUtil.generateToken(username, UserRole.GRAND_EMPLOYEE);
        String tokenClient = jwtUtil.generateToken(username, UserRole.CURRENT_CLIENT);
        String tokenBlocked = jwtUtil.generateToken(username, UserRole.BLOCKED_CLIENT);

        assertEquals("ROLE_MASTER", jwtUtil.extractRole(tokenMaster));
        assertEquals("ROLE_GRAND_EMPLOYEE", jwtUtil.extractRole(tokenEmployee));
        assertEquals("ROLE_CURRENT_CLIENT", jwtUtil.extractRole(tokenClient));
        assertEquals("ROLE_BLOCKED_CLIENT", jwtUtil.extractRole(tokenBlocked));
    }

    @Test
    @DisplayName("Токен содержит правильные claims")
    void token_ContainsCorrectClaims() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;
        String token = jwtUtil.generateToken(username, role);

        String extractedUsername = jwtUtil.extractUsername(token);
        String extractedRole = jwtUtil.extractRole(token);
        Date extractedExpiration = jwtUtil.extractExpiration(token);

        assertEquals(username, extractedUsername);
        assertEquals(role.getRoleName(), extractedRole);
        assertNotNull(extractedExpiration);
    }

    @Test
    @DisplayName("Токен уникален для каждого вызова")
    void generateToken_UniqueTokens() {
        String username = "testuser";
        UserRole role = UserRole.CURRENT_CLIENT;

        String token1 = jwtUtil.generateToken(username, role);
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        String token2 = jwtUtil.generateToken(username, role);

        assertNotEquals(token1, token2);
    }
}
