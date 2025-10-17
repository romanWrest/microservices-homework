package roman.dev.accountprocessing.Entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserRole {

    MASTER("ROLE_MASTER", "Мастер - полный доступ ко всем операциям"),
    GRAND_EMPLOYEE("ROLE_GRAND_EMPLOYEE", "Старший сотрудник - редактирование и удаление продуктов"),
    CURRENT_CLIENT("ROLE_CURRENT_CLIENT", "Текущий клиент - базовый доступ"),
    BLOCKED_CLIENT("ROLE_BLOCKED_CLIENT", "Заблокированный клиент - доступ запрещен");

    private final String roleName;
    private final String description;
}
