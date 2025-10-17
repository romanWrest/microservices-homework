package roman.dev.accountprocessing.aspect.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для логирования исходящих HTTP запросов.
 * Используется с AfterReturning advice для логирования результатов выполнения HTTP запросов.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface HttpOutcomeRequestLog {
}
