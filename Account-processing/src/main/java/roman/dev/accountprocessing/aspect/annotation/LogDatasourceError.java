package roman.dev.accountprocessing.aspect.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для логирования ошибок при работе с источниками данных.
 * При возникновении исключения отправляет сообщение в Kafka топик service_logs
 * или сохраняет в БД, если топик недоступен.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogDatasourceError {

    /**
     * Тип лога (ERROR, WARNING, INFO)
     */
    String logType() default "ERROR";
}
