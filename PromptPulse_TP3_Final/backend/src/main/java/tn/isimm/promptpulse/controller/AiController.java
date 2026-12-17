package tn.isimm.promptpulse.controller;
import tn.isimm.promptpulse.dto.*;
import tn.isimm.promptpulse.service.AiAssistantService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
@RestController @RequestMapping("/api/ai")
public class AiController {
 private final AiAssistantService service;
 public AiController(AiAssistantService service){this.service=service;}
 @PostMapping("/ask") public AiAskResponse ask(@Valid @RequestBody AiAskRequest r){return new AiAskResponse(service.ask(r.question(),r.conversationId()),r.conversationId());}
 @GetMapping(value="/stream",produces=MediaType.TEXT_EVENT_STREAM_VALUE)
 public Flux<String> stream(@RequestParam String question,@RequestParam String conversationId){return service.stream(question,conversationId);}
}
