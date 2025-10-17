package roman.dev.accountprocessing.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.Logging.ServiceLogMessage;
import roman.dev.accountprocessing.aspect.annotation.HttpOutcomeRequestLog;
import roman.dev.accountprocessing.service.LoggingService;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * Аспект для логирования исходящих HTTP запросов
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class HttpOutcomeRequestLogAspect {

    private final LoggingService loggingService;
    private final ObjectMapper objectMapper;

    /**
     * Логирование успешного выполнения HTTP запроса (AfterReturning)
     */
    @AfterReturning(
            pointcut = "@annotation(httpOutcomeRequestLog)",
            returning = "result"
    )
    public void logHttpRequest(
            JoinPoint joinPoint,
            HttpOutcomeRequestLog httpOutcomeRequestLog,
            Object result
    ) {
        try {
            // Получаем информацию о методе
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String methodSignature = signature.toShortString();

            // Получаем входные параметры
            String inputParameters = getInputParameters(joinPoint);

            // Получаем ответ
            String responseBody = getResponseBody(result);

            // Создаем сообщение для лога
            ServiceLogMessage logMessage = ServiceLogMessage.builder()
                    .timestamp(LocalDateTime.now())
                    .methodSignature(methodSignature)
                    .inputParameters(inputParameters)
                    .responseBody(responseBody)
                    .responseStatus("SUCCESS")
                    .build();

            // Тип лога всегда INFO для успешных HTTP запросов
            String logType = "INFO";

            // Выводим информацию в консоль
            log.info("[HTTP Request] {}: Method={}, Params={}, Response={}",
                    logType, methodSignature, inputParameters, responseBody);

            // Отправляем лог в Kafka (или сохраняем в БД при недоступности топика)
            loggingService.sendLog(logMessage, logType);

        } catch (Exception e) {
            log.error("Критическая ошибка в аспекте HttpOutcomeRequestLogAspect: {}", e.getMessage(), e);
        }
    }

    /**
     * Получение входных параметров метода в формате JSON
     */
    private String getInputParameters(JoinPoint joinPoint) {
        try {
            Object[] args = joinPoint.getArgs();
            if (args == null || args.length == 0) {
                return "Нет параметров";
            }
            return objectMapper.writeValueAsString(args);
        } catch (Exception e) {
            log.warn("Не удалось сериализовать входные параметры: {}", e.getMessage());
            return Arrays.toString(joinPoint.getArgs());
        }
    }

    /**
     * Получение тела ответа в формате JSON
     */
    private String getResponseBody(Object result) {
        try {
            if (result == null) {
                return "Нет ответа";
            }
            return objectMapper.writeValueAsString(result);
        } catch (Exception e) {
            log.warn("Не удалось сериализовать ответ: {}", e.getMessage());
            return result.toString();
        }
    }
}
