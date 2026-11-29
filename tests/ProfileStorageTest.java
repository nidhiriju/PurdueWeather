import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfileStorageTest {

    @Test
    public void nameWithCommaIsRejected() {
        Profile badName = new Profile("Smith, John", 40, 90, 15, 1);
        assertThrows(IllegalArgumentException.class, () -> ProfileStorage.saveProfile(badName));
    }
}