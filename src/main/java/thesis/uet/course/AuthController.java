package thesis.uet.course;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "auth/register";
    }

    @GetMapping("/")
    public String homePage() {
        return "user/home";
    }

    @GetMapping("/courses")
    public String coursesPage() {
        return "user/courses";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/admin/courses")
    public String adminCourses() {
        return "admin/courses";
    }

    @GetMapping("/admin/users")
    public String adminUser() {
        return "admin/users";
    }

    @GetMapping("/admin/roles")
    public String adminRoles() {
        return "admin/roles";
    }

    @GetMapping("/admin/lessons")
    public String adminLessons() {
        return "admin/lessons";
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "user/about";
    }

    @GetMapping("/practice")
    public String practicePage() {
        return "user/practice";
    }

    @GetMapping("/problem")
    public String problemPage() {
        return "user/problem";
    }

    @GetMapping("/submissions")
    public String submissionsPage() {
        return "user/submissions";
    }
}