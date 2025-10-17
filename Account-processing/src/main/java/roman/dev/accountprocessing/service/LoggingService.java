package roman.dev.accountprocessing.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import roman.dev.accountprocessing.Entity.ErrorLogEntity;
import roman.dev.accountprocessing.repository.ErrorLogRepository;
import roman.dev.starter.log.dto.ServiceLogMessage;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoggingService implements roman.dev.starter.log.service.LoggingService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ErrorLogRepository errorLogRepository;
    private final ObjectMapper objectMapper;

    @Value("${spring.application.name}")
    private String serviceName;

    private static final String SERVICE_LOGS_TOPIC = "service_logs";
    private static final String TYPE_HEADER = "type";

    /**
     * Отправка лога в Kafka топик service_logs
     * Если не удалось отправить в Kafka, сохраняет в БД
     */
    public void sendLog(ServiceLogMessage logMessage, String logType) {
        try {
            Message<ServiceLogMessage> message = MessageBuilder
                    .withPayload(logMessage)
                    .setHeader(KafkaHeaders.TOPIC, SERVICE_LOGS_TOPIC)
                    .setHeader(KafkaHeaders.KEY, serviceName)
                    .setHeader(TYPE_HEADER, logType)
                    .build();

            kafkaTemplate.send(message).get();
            log.info("Лог успешно отправлен в Kafka: {}", logType);
        } catch (Exception e) {
            log.error("Ошибка отправки лога в Kafka, сохраняем в БД: {}", e.getMessage());
            saveLogToDatabase(logMessage, logType);
        }
    }

    /**
     * Сохранение лога в таблицу error_log
     */
    private void saveLogToDatabase(ServiceLogMessage logMessage, String logType) {
        try {
            ErrorLogEntity errorLog = new ErrorLogEntity();
            errorLog.setTimestamp(logMessage.getTimestamp());
            errorLog.setServiceName(serviceName);
            errorLog.setLog_type(logType);
            errorLog.setMethodSignature(logMessage.getMethodSignature());
            errorLog.setExceptionsMessage(logMessage.getExceptionMessage());
            errorLog.setStackTrace(logMessage.getExceptionStackTrace());
            errorLog.setInputParams(logMessage.getInputParameters());

            errorLogRepository.save(errorLog);
            log.info("Лог успешно сохранен в БД");
        } catch (Exception e) {
            log.error("Критическая ошибка: не удалось сохранить лог ни в Kafka, ни в БД: {}", e.getMessage());
        }
    }

    /**
     * Вывод информации об ошибке в консоль
     */
    public void logToConsole(ServiceLogMessage logMessage, String logType) {
        try {
            String jsonLog = objectMapper.writeValueAsString(logMessage);
            log.error("[{}] {}: {}", logType, serviceName, jsonLog);
        } catch (Exception e) {
            log.error("Ошибка вывода лога в консоль: {}", e.getMessage());
        }
    }
}
