package uiTests;

import Selenoid.AllureLogsExtension;
import listener.FailListener;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({AllureLogsExtension.class, FailListener.class})
public class BaseTest {

    @AfterAll
    public static void saveFailed() {
        FailListener.saveFailedTests();
    }
}
