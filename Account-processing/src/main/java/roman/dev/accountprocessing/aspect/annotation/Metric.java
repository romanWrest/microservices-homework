package roman.dev.accountprocessing.aspect.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для измерения времени выполнения метода.
 * Если время выполнения превышает лимит из конфигурации,
 * отправляется сообщение в Kafka топик service_logs с типом WARNING.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Metric {
}
