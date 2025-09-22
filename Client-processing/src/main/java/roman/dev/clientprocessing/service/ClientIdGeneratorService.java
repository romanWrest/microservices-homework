package roman.dev.clientprocessing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import roman.dev.clientprocessing.repository.ClientRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientIdGeneratorService {

    private final ClientRepository clientRepository;

    public String generateClientId(String regionCode, String branchCode) {
        String pattern = regionCode + branchCode + "%";
        Optional<String> maxClientIdOpt = clientRepository.findMaxClientIdByPattern(pattern);

        long nextSequence = 1;
        if (maxClientIdOpt.isPresent()) {
            String maxClientId = maxClientIdOpt.get();
            if (maxClientId.length() == 12) {
                String sequentialPart = maxClientId.substring(4);
                nextSequence = Long.parseLong(sequentialPart) + 1;
            }
        }

        return regionCode + branchCode + String.format("%08d", nextSequence);
    }
}