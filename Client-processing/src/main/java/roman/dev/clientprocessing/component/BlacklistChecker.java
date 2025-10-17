package roman.dev.clientprocessing.component;

public interface BlacklistChecker {
    boolean isClientInBlacklist(String login, String email);
}
