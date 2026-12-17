package tn.isimm.promptpulsemcp.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="usage_logs")
public class UsageLog {
 @Id private Long id;
 @Column(name="input_tokens") private Long inputTokens;
 @Column(name="output_tokens") private Long outputTokens;
 @Column(name="used_at") private LocalDateTime usedAt;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="engineer_id") private Engineer engineer;
 protected UsageLog(){}
}
