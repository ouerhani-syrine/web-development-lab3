package tn.isimm.promptpulsemcp.repository;
import tn.isimm.promptpulsemcp.model.UsageLog;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
public interface UsageLogRepository extends JpaRepository<UsageLog,Long>{
 @Query("select coalesce(sum(u.inputTokens + u.outputTokens),0) from UsageLog u where u.engineer.id=:id and u.usedAt>=:start and u.usedAt<:end")
 Long sumMonthly(@Param("id") Long id,@Param("start") LocalDateTime start,@Param("end") LocalDateTime end);
}
