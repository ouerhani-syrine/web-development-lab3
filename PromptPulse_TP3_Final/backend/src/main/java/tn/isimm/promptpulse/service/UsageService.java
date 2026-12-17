package tn.isimm.promptpulse.service;
import tn.isimm.promptpulse.dto.*;
import tn.isimm.promptpulse.exception.*;
import tn.isimm.promptpulse.model.*;
import tn.isimm.promptpulse.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.List;
@Service
public class UsageService {
 private final EngineerRepository engineers; private final LlmModelRepository models; private final UsageLogRepository usages;
 public UsageService(EngineerRepository e,LlmModelRepository m,UsageLogRepository u){engineers=e;models=m;usages=u;}
 @Transactional
 public UsageResponse recordUsage(UsageRequest r){
  Engineer e=engineers.findById(r.engineerId()).orElseThrow(()->new NotFoundException("Engineer not found: "+r.engineerId()));
  LlmModel m=models.findById(r.modelId()).orElseThrow(()->new NotFoundException("Model not found: "+r.modelId()));
  if(!e.isActive()) throw new BadRequestException("Engineer is inactive");
  if(!m.isActive()) throw new BadRequestException("Model is inactive");
  if(r.inputTokens()<0||r.outputTokens()<0) throw new BadRequestException("Token quantities must be non-negative");
  if(!e.getModels().contains(m)) throw new BadRequestException("This model is not assigned to the engineer");
  UsageLog saved=usages.save(new UsageLog(e,m,r.inputTokens(),r.outputTokens(),r.purpose(),LocalDateTime.now()));
  return toResponse(saved);
 }
 @Transactional(readOnly=true)
 public List<UsageResponse> getAllUsages(){return usages.findAllWithNames().stream().map(this::toResponse).toList();}
 @Transactional(readOnly=true)
 public QuotaResponse getQuota(Long id){
  Engineer e=engineers.findById(id).orElseThrow(()->new NotFoundException("Engineer not found: "+id));
  LocalDate today=LocalDate.now(); LocalDateTime start=today.withDayOfMonth(1).atStartOfDay(); LocalDateTime end=start.plusMonths(1);
  long consumed=usages.sumMonthlyTokens(id,start,end)==null?0:usages.sumMonthlyTokens(id,start,end);
  long limit=e.getMonthlyTokenLimit(); double pct=limit==0?0.0:(consumed*100.0/limit);
  String status=pct>=100?"Quota reached":pct>=80?"Near limit":"Normal";
  return new QuotaResponse(id,e.getFullName(),consumed,limit,Math.max(0,limit-consumed),Math.round(pct*100.0)/100.0,status);
 }
 private UsageResponse toResponse(UsageLog u){return new UsageResponse(u.getId(),u.getEngineer().getId(),u.getEngineer().getFullName(),u.getLlmModel().getId(),u.getLlmModel().getModelName(),u.getInputTokens(),u.getOutputTokens(),u.getPurpose(),u.getUsedAt());}
}
