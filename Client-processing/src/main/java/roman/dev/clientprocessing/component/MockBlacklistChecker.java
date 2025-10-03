package roman.dev.clientprocessing.component;

import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class MockBlacklistChecker implements BlacklistChecker {

    private final Set<String> blacklistedLogins = new HashSet<>();
    private final Set<String> blacklistedEmails = new HashSet<>();

    public MockBlacklistChecker() {
        blacklistedLogins.add("BadClient");
        blacklistedEmails.add("bad.client@example.com");
    }

    @Override
    public boolean isClientInBlacklist(String clientId, String email) {
        return blacklistedLogins.contains(clientId) ||
                blacklistedEmails.contains(email);
    }
}
