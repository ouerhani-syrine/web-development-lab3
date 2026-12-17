package tn.isimm.promptpulse.model;
import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(name="engineers")
public class Engineer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="full_name", nullable=false, length=120) private String fullName;
 @Column(nullable=false, length=80) private String team;
 @Column(name="monthly_token_limit", nullable=false) private Long monthlyTokenLimit;
 @Column(nullable=false) private boolean active=true;
 @OneToMany(mappedBy="engineer", cascade=CascadeType.ALL, orphanRemoval=true)
 private List<UsageLog> usageLogs = new ArrayList<>();
 @ManyToMany
 @JoinTable(name="engineer_models",
  joinColumns=@JoinColumn(name="engineer_id"),
  inverseJoinColumns=@JoinColumn(name="model_id"))
 private Set<LlmModel> models = new HashSet<>();
 public Engineer() {}
 public Engineer(String fullName,String team,Long monthlyTokenLimit,boolean active){this.fullName=fullName;this.team=team;this.monthlyTokenLimit=monthlyTokenLimit;this.active=active;}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getTeam(){return team;} public void setTeam(String v){team=v;}
 public Long getMonthlyTokenLimit(){return monthlyTokenLimit;} public void setMonthlyTokenLimit(Long v){monthlyTokenLimit=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
 public List<UsageLog> getUsageLogs(){return usageLogs;} public void setUsageLogs(List<UsageLog> v){usageLogs=v;}
 public Set<LlmModel> getModels(){return models;} public void setModels(Set<LlmModel> v){models=v;}
}
