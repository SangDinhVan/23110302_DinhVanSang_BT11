package sang.com.web;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/ping")
    public ResponseEntity<?> ping(){ return ResponseEntity.ok("admin-ok"); }
}