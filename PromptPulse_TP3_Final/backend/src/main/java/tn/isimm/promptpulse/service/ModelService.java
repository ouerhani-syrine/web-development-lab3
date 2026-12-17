package tn.isimm.promptpulse.service;
import tn.isimm.promptpulse.dto.ModelResponse;
import tn.isimm.promptpulse.repository.LlmModelRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ModelService {
 private final LlmModelRepository repository;
 public ModelService(LlmModelRepository repository){this.repository=repository;}
 public List<ModelResponse> getAll(){return repository.findAll().stream().map(m->new ModelResponse(m.getId(),m.getProvider(),m.getModelName(),m.isActive())).toList();}
}
