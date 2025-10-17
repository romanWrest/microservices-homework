package roman.dev.accountprocessing.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "error_logs")
@Getter
@Setter
@RequiredArgsConstructor
public class ErrorLogEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "time_stamp")
    private LocalDateTime timestamp;

    @Column(name = "service_name")
    private String serviceName;

    @Column(name = "log_type")
    private String log_type; //Оставлю string, чтобы избежать
                            //дальнейшие возможные несостыковки
    @Column(name = "method_signature")
    private String methodSignature;

    @Column(name = "exceptions_message")
    private String exceptionsMessage;

    @Column(name = "stack_trace")
    private String stackTrace;

    @Column(name = "input_params")
    private String inputParams;

}
