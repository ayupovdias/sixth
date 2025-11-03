package kz.dias.aiupov.de.controllers;

import kz.dias.aiupov.de.entities.ApplicationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import kz.dias.aiupov.de.service.impl.ApplicationRequestServiceImpl;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CrmController {
    @Autowired
    private ApplicationRequestServiceImpl app;

    @GetMapping
    public String mainPage(Model model){
        List<ApplicationRequest> newLists=app.getHandled(false);
        List<ApplicationRequest> handledLists=app.getHandled(true);
        model.addAttribute("newApps",newLists);
        model.addAttribute("handledApps",handledLists);

        return "crm.html";
    }
    @GetMapping(value="new")
    public String newPage(Model model){
        model.addAttribute("newApps", app.getHandled(false));
        return "new.html";
    }
    @GetMapping(value="handled")
    public String handledPage(Model model){
        model.addAttribute("handledApps", app.getHandled(true));
        return "handled.html";
    }
    @GetMapping(value="/add")
    public String addPage(){
        return "form.html";
    }
    @PostMapping(value="/add")
    public String addP(@RequestParam(name="username") String username,
                       @RequestParam(name="course") String course,
                       @RequestParam(name="phone") String phone,
                       @RequestParam(name="comment") String comment){
        ApplicationRequest apply=new ApplicationRequest();
        apply.setUserName(username);
        apply.setCourseName(course);
        apply.setComment(comment);
        apply.setPhone(phone);
        apply.setHandled(false);
        app.setApplication(apply);

        return "redirect:/";
    }
    @GetMapping(value="/detail/{id}")
    public String de(Model model, @PathVariable("id") Long id) {
        ApplicationRequest application = app.getApplication(id);
        if (application != null) {
            model.addAttribute("app", application);
            return "detail.html";
        }
        model.addAttribute("id", id);
        return "notFound.html";

    }
    @PostMapping(value="/handle")
    public String ha(@RequestParam(name="id") Long id,
                     @RequestParam(name="username") String username,
                     @RequestParam(name="course") String course,
                     @RequestParam(name="phone") String phone,
                     @RequestParam(name="comment") String comment){
        ApplicationRequest apply=new ApplicationRequest();
        apply.setUserName(username);
        apply.setCourseName(course);
        apply.setPhone(phone);
        apply.setComment(comment);
        app.updateApplication(id,apply);
        return "redirect:/detail/"+id;
    }
    @PostMapping(value="/delete")
    public String de(@RequestParam(name="id") Long id){
        app.deleteApplication(id);
        return "redirect:/";
    }
}
