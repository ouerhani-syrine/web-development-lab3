package tn.isimm.promptpulsemcp.model;
import jakarta.persistence.*;
@Entity @Table(name="engineers")
public class Engineer {
 @Id private Long id;
 @Column(name="full_name") private String fullName;
 @Column(name="monthly_token_limit") private Long monthlyTokenLimit;
 @Column private boolean active;
 protected Engineer(){}
 public Long getId(){return id;} public String getFullName(){return fullName;}
 public Long getMonthlyTokenLimit(){return monthlyTokenLimit;} public boolean isActive(){return active;}
}
