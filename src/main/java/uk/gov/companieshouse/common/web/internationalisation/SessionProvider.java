package uk.gov.companieshouse.common.web.internationalisation;


import uk.gov.companieshouse.session.Session;
import uk.gov.companieshouse.session.handler.SessionHandler;

import java.util.Map;

public class SessionProvider {
    public Map<String, Object> getSessionDataFromContext() {
        return SessionHandler.getSessionDataFromContext();
    }

    public Session getSessionFromContext() {
        return SessionHandler.getSessionFromContext();
    }
}
