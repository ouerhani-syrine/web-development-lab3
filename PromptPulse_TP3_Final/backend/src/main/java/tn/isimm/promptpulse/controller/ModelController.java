package tn.isimm.promptpulse.controller;
import tn.isimm.promptpulse.dto.ModelResponse;
import tn.isimm.promptpulse.service.ModelService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/models")
public class ModelController {
 private final ModelService service;
 public ModelController(ModelService service){this.service=service;}
 @GetMapping public List<ModelResponse> getAll(){return service.getAll();}
}
