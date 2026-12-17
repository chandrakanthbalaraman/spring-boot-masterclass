package dev.learning.spring.phase02.scope;

import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

/**
 * One instance per HTTP session — state survives across requests in the same session.
 */
@Component
@SessionScope(proxyMode = ScopedProxyMode.TARGET_CLASS)
public class OperatorWorkspace {

    private String operatorName = "anonymous";
    private String lastReportReference;

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getLastReportReference() {
        return lastReportReference;
    }

    public void rememberLastReport(String reportReference) {
        this.lastReportReference = reportReference;
    }

    // TODO: decide what else belongs in a session-scoped workspace.
    // Examples: last viewed maintenance id, a short recent-ids list, or a UI preference.
}
