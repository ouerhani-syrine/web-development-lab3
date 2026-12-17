package tn.isimm.promptpulse.model;
import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(name="llm_models")
public class LlmModel {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=80) private String provider;
 @Column(name="model_name",nullable=false,length=120) private String modelName;
 @Column(nullable=false) private boolean active=true;
 @ManyToMany(mappedBy="models") private Set<Engineer> engineers=new HashSet<>();
 @OneToMany(mappedBy="llmModel",cascade=CascadeType.ALL,orphanRemoval=true) private List<UsageLog> usageLogs=new ArrayList<>();
 public LlmModel(){}
 public LlmModel(String provider,String modelName,boolean active){this.provider=provider;this.modelName=modelName;this.active=active;}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getProvider(){return provider;} public void setProvider(String v){provider=v;}
 public String getModelName(){return modelName;} public void setModelName(String v){modelName=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
 public Set<Engineer> getEngineers(){return engineers;} public void setEngineers(Set<Engineer> v){engineers=v;}
 public List<UsageLog> getUsageLogs(){return usageLogs;} public void setUsageLogs(List<UsageLog> v){usageLogs=v;}
}
