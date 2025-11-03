package kz.dias.aiupov.de.service;

import kz.dias.aiupov.de.entities.ApplicationRequest;

import java.util.List;
public interface ApplicationRequestService {
    List<ApplicationRequest> getApplications();
    ApplicationRequest getApplication(Long id);
    void setApplication(ApplicationRequest appl);
    void updateApplication(Long id, ApplicationRequest appl);
    void deleteApplication(Long id);
    List<ApplicationRequest> getHandled(boolean b);
}
