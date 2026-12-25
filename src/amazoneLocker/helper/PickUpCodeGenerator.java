package amazoneLocker.helper;

import java.security.SecureRandom;
import java.util.Set;

public class PickUpCodeGenerator {

    private final SecureRandom random = new SecureRandom();

    public String generateCode(Set<String> usedCode) {
        if(usedCode.size() >= 900000) {
            throw new IllegalStateException("No pickup codes available");
        }

        String code;
        do {
            code = String.valueOf(100000 + random.nextInt(900000));
        } while(usedCode.contains(code));

        return code;
    }
}
