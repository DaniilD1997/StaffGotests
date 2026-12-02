package Selenoid;

import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class AllureLogsExtension implements AfterTestExecutionCallback {
    @Override
    public void afterTestExecution(ExtensionContext extensionContext) throws Exception {
        extensionContext.getExecutionException().ifPresent(x -> {
            AllureLogsAttachment.pageSource();
            AllureLogsAttachment.pageScreen();
            AllureLogsAttachment.getLogs();
        });
    }
}
