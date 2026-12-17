package tn.isimm.promptpulse.service;
import tn.isimm.promptpulse.dto.EngineerResponse;
import tn.isimm.promptpulse.repository.EngineerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EngineerService {
 private final EngineerRepository repository;
 public EngineerService(EngineerRepository repository){this.repository=repository;}
 public List<EngineerResponse> getAll(){return repository.findAll().stream().map(e->new EngineerResponse(e.getId(),e.getFullName(),e.getTeam(),e.getMonthlyTokenLimit(),e.isActive())).toList();}
}
