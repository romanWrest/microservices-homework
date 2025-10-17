package roman.dev.accountprocessing.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.Logging.ServiceLogMessage;
import roman.dev.accountprocessing.aspect.annotation.LogDatasourceError;
import roman.dev.accountprocessing.service.LoggingService;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * Аспект для логирования ошибок при работе с источниками данных
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LogDatasourceErrorAspect {

    private final LoggingService loggingService;
    private final ObjectMapper objectMapper;

    /**
     * Обработка исключений в методах с аннотацией @LogDatasourceError
     */
    @AfterThrowing(
            pointcut = "@annotation(logDatasourceError)",
            throwing = "exception"
    )
    public void handleDatasourceError(
            JoinPoint joinPoint,
            LogDatasourceError logDatasourceError,
            Throwable exception
    ) {
        try {
            // Получаем информацию о методе
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String methodSignature = signature.toShortString();

            // Получаем входные параметры
            String inputParameters = getInputParameters(joinPoint);

            // Получаем stack trace
            String stackTrace = getStackTrace(exception);

            // Создаем сообщение для лога
            ServiceLogMessage logMessage = ServiceLogMessage.builder()
                    .timestamp(LocalDateTime.now())
                    .methodSignature(methodSignature)
                    .exceptionMessage(exception.getMessage())
                    .exceptionStackTrace(stackTrace)
                    .inputParameters(inputParameters)
                    .build();

            // Получаем тип лога из аннотации
            String logType = logDatasourceError.logType();

            // Выводим информацию в консоль
            loggingService.logToConsole(logMessage, logType);

            // Отправляем лог в Kafka (или сохраняем в БД при недоступности топика)
            loggingService.sendLog(logMessage, logType);

        } catch (Exception e) {
            log.error("Критическая ошибка в аспекте LogDatasourceErrorAspect: {}", e.getMessage(), e);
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
     * Получение stack trace в виде строки
     */
    private String getStackTrace(Throwable throwable) {
        try {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            throwable.printStackTrace(pw);
            return sw.toString();
        } catch (Exception e) {
            log.warn("Не удалось получить stack trace: {}", e.getMessage());
            return throwable.toString();
        }
    }
}
