package org.main.handlingsecurity.controller;


import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.main.handlingsecurity.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RequiredArgsConstructor
@Controller
public class AuthController {

    private final UserService userService;

    @GetMapping({"/","/login-page"})
    public String loginPage( @RequestParam @Nullable String error, RedirectAttributes redirectAttributes){
        // if error occurs
        if(error != null && error.equals("true")){
            redirectAttributes.addFlashAttribute("error","Invalid username or password.");
            return "redirect:/login-page";
        }

        // else
        return "login-page";
    }

    @GetMapping("/registration-page")
    public String registration(){

        return "registration-page";
    }

    @PostMapping("/registration-page")
    public String doRegister(@RequestParam String fName, @RequestParam String lName,
                             @RequestParam String username, @RequestParam String password, RedirectAttributes redirectAttributes){
        try{
            userService.registerUser(fName,lName,username,password);
            redirectAttributes.addFlashAttribute("success","Registration successful.");
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("error",e.getMessage());
        }

        return "redirect:/registration-page";

    }


    @GetMapping("/dashboard")
    public String dashboardPage(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = false;
        for (GrantedAuthority authority: authentication.getAuthorities()){
            if("ADMIN".equals(authority.getAuthority())){
                isAdmin = true;
//                break;
            }
        }

        if (isAdmin) {
            return "redirect:/admin/dashboard"; // redirect to adminPage controller
        } else {
            return "redirect:/user/dashboard"; // redirect to userPage controller
        }
    }

    @GetMapping("/admin/dashboard")
    public String adminPage(Model model){

        return "/admin-dashboard";
    }

    @GetMapping("/user/dashboard")
    public String userPage(Model model){

        return "/user-dashboard";
    }
}
