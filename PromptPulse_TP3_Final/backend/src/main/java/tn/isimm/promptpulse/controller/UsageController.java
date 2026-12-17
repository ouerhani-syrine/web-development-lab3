package tn.isimm.promptpulse.controller;
import tn.isimm.promptpulse.dto.*;
import tn.isimm.promptpulse.service.UsageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api")
public class UsageController {
 private final UsageService service;
 public UsageController(UsageService service){this.service=service;}
 @GetMapping("/usages") public List<UsageResponse> getAll(){return service.getAllUsages();}
 @PostMapping("/usages") @ResponseStatus(HttpStatus.CREATED)
 public UsageResponse create(@Valid @RequestBody UsageRequest request){return service.recordUsage(request);}
 @GetMapping("/engineers/{id}/quota") public QuotaResponse quota(@PathVariable Long id){return service.getQuota(id);}
}
