package tn.isimm.promptpulse.repository;
import tn.isimm.promptpulse.model.UsageLog;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;
public interface UsageLogRepository extends JpaRepository<UsageLog,Long> {
 @Query("select coalesce(sum(u.inputTokens + u.outputTokens), 0) from UsageLog u where u.engineer.id = :engineerId and u.usedAt >= :start and u.usedAt < :end")
 Long sumMonthlyTokens(@Param("engineerId") Long engineerId,@Param("start") LocalDateTime start,@Param("end") LocalDateTime end);
 @Query("select u from UsageLog u join fetch u.engineer join fetch u.llmModel order by u.usedAt desc")
 List<UsageLog> findAllWithNames();
}
