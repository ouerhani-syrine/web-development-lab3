package tn.isimm.promptpulse.controller;
import tn.isimm.promptpulse.dto.EngineerResponse;
import tn.isimm.promptpulse.service.EngineerService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/engineers")
public class EngineerController {
 private final EngineerService service;
 public EngineerController(EngineerService service){this.service=service;}
 @GetMapping public List<EngineerResponse> getAll(){return service.getAll();}
}
