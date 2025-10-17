package roman.dev.accountprocessing.aspect.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для кэширования записей из базы данных.
 * Перед выполнением запроса к БД проверяется наличие записи в кэше.
 *
 * Ключ кэша:
 * - Первичный ключ (Long id), если это запрос по ID
 * - hashCode объекта параметров, если это сложный запрос
 *
 * Время жизни записи в кэше задается в application.yml
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Cached {

    /**
     * Имя кэша (опционально, для разных типов сущностей)
     */
    String cacheName() default "default";

    /**
     * Использовать ли первый параметр метода как ключ кэша
     */
    boolean useFirstParamAsKey() default true;
}
