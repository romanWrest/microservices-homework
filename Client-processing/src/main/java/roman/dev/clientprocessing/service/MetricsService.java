package roman.dev.clientprocessing.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import roman.dev.clientprocessing.Entity.enums.Status;
import roman.dev.clientprocessing.repository.ClientProductRepository;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class MetricsService {

    private final ClientProductRepository clientProductRepository;
    private final MeterRegistry meterRegistry;
    private final Map<String, Counter> productCounters = new HashMap<>();

    public MetricsService(ClientProductRepository clientProductRepository, MeterRegistry meterRegistry) {
        this.clientProductRepository = clientProductRepository;
        this.meterRegistry = meterRegistry;
        initializeCounters();
    }

    private void initializeCounters() {
        String[] productTypes = {"DC", "CC", "SA", "LA", "MA"};

        for (String productType : productTypes) {
            Counter counter = Counter.builder("client_products_open_total")
                    .description("Количество открытых продуктов по типу")
                    .tag("product_type", productType)
                    .tag("status", "ACTIVE")
                    .register(meterRegistry);

            productCounters.put(productType, counter);
        }

        log.info("Prometheus метрики инициализированы для типов продуктов: {}", Arrays.toString(productTypes));
    }

    public void incrementProductCounter(String productType) {
        Counter counter = productCounters.get(productType);
        if (counter != null) {
            counter.increment();
            log.debug("Счётчик продукта {} увеличен", productType);
        } else {
            log.warn("Счётчик для типа продукта {} не найден", productType);
        }
    }

    @Scheduled(fixedDelay = 60000)
    public void updateActiveProductsGauge() {
        try {
            Long activeProductsCount = clientProductRepository.countByStatus(Status.ACTIVE);

            meterRegistry.gauge("client_products_active_count",
                    Arrays.asList(Tag.of("status", "ACTIVE")),
                    activeProductsCount != null ? activeProductsCount : 0L);

            log.debug("Обновлена метрика активных продуктов: {}", activeProductsCount);
        } catch (Exception e) {
            log.error("Ошибка при обновлении метрики активных продуктов: {}", e.getMessage(), e);
        }
    }

    @Scheduled(fixedDelay = 60000)
    public void updateTotalProductsGauge() {
        try {
            Long totalCount = clientProductRepository.count();

            meterRegistry.gauge("client_products_total_count",
                    totalCount != null ? totalCount : 0L);

            log.debug("Обновлена метрика общего количества продуктов: {}", totalCount);
        } catch (Exception e) {
            log.error("Ошибка при обновлении метрики общего количества продуктов: {}", e.getMessage(), e);
        }
    }

    @Scheduled(fixedDelay = 60000)
    public void updateProductsByStatusGauge() {
        try {
            for (Status status : Status.values()) {
                Long count = clientProductRepository.countByStatus(status);

                meterRegistry.gauge("client_products_by_status",
                        Arrays.asList(Tag.of("status", status.name())),
                        count != null ? count : 0L);

                log.debug("Обновлена метрика продуктов со статусом {}: {}", status, count);
            }
        } catch (Exception e) {
            log.error("Ошибка при обновлении метрик по статусам: {}", e.getMessage(), e);
        }
    }
}
