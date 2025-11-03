package kz.dias.aiupov.de.service.impl;

import kz.dias.aiupov.de.entities.ApplicationRequest;
import kz.dias.aiupov.de.service.ApplicationRequestService;
import kz.dias.aiupov.de.repositories.ApplicationRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ApplicationRequestServiceImpl implements ApplicationRequestService{
    @Autowired
    private ApplicationRequestRepository app;

    @Override
    public List<ApplicationRequest> getApplications(){
        return app.findAll();
    }
    @Override
    public ApplicationRequest getApplication(Long id){
        return app.findById(id).orElse(null);
    }
    @Override
    public void setApplication(ApplicationRequest appl){
        app.save(appl);
    }
    @Override
    public void updateApplication(Long id, ApplicationRequest appl){
        ApplicationRequest appli=getApplication(id);
        if(appli!=null) {
            appli.setUserName(appl.getUserName());
            appli.setCourseName(appl.getCourseName());
            appli.setComment(appl.getComment());
            appli.setPhone(appl.getPhone());
            appli.setHandled(true);
            app.save(appli);
        }
    }
    @Override
    public void deleteApplication(Long id){
        app.deleteById(id);

    }
    @Override
    public List<ApplicationRequest> getHandled(boolean b){
        return app.findByHandled(b);
    }
}
