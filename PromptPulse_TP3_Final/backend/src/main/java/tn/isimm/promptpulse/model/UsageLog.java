package tn.isimm.promptpulse.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="usage_logs")
public class UsageLog {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="engineer_id",nullable=false) private Engineer engineer;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="model_id",nullable=false) private LlmModel llmModel;
 @Column(name="input_tokens",nullable=false) private Long inputTokens;
 @Column(name="output_tokens",nullable=false) private Long outputTokens;
 @Column(nullable=false,length=255) private String purpose;
 @Column(name="used_at",nullable=false) private LocalDateTime usedAt;
 public UsageLog(){}
 public UsageLog(Engineer e,LlmModel m,Long in,Long out,String purpose,LocalDateTime date){this.engineer=e;this.llmModel=m;this.inputTokens=in;this.outputTokens=out;this.purpose=purpose;this.usedAt=date;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Engineer getEngineer(){return engineer;} public void setEngineer(Engineer v){engineer=v;}
 public LlmModel getLlmModel(){return llmModel;} public void setLlmModel(LlmModel v){llmModel=v;}
 public Long getInputTokens(){return inputTokens;} public void setInputTokens(Long v){inputTokens=v;}
 public Long getOutputTokens(){return outputTokens;} public void setOutputTokens(Long v){outputTokens=v;}
 public String getPurpose(){return purpose;} public void setPurpose(String v){purpose=v;}
 public LocalDateTime getUsedAt(){return usedAt;} public void setUsedAt(LocalDateTime v){usedAt=v;}
}
