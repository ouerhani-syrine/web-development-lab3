package tn.isimm.promptpulsemcp.tools;
import tn.isimm.promptpulsemcp.repository.*;
import org.springframework.stereotype.Component;
import org.springframework.ai.mcp.server.annotation.McpTool;
import org.springframework.ai.mcp.server.annotation.McpToolParam;
import java.time.*;
@Component
public class MonthlyUsageTools {
 private final EngineerRepository engineers; private final UsageLogRepository usages;
 public MonthlyUsageTools(EngineerRepository e,UsageLogRepository u){engineers=e;usages=u;}
 @McpTool(name="getMonthlyUsage", description="Read the current month's token consumption and quota for an engineer by full name.")
 public String getMonthlyUsage(@McpToolParam(description="Full name of the engineer") String fullName){
  var engineer=engineers.findByFullNameIgnoreCase(fullName);
  if(engineer.isEmpty()) return "Engineer not found: "+fullName;
  var e=engineer.get(); LocalDateTime start=LocalDate.now().withDayOfMonth(1).atStartOfDay();
  long consumed=usages.sumMonthly(e.getId(),start,start.plusMonths(1));
  long quota=e.getMonthlyTokenLimit(); double pct=quota==0?0:consumed*100.0/quota;
  String status=pct>=100?"Quota reached":pct>=80?"Near limit":"Normal";
  return "Engineer: "+e.getFullName()+", consumed tokens: "+consumed+", quota: "+quota+
   ", remaining tokens: "+Math.max(0,quota-consumed)+", usage: "+String.format("%.2f",pct)+"%, status: "+status;
 }
}
