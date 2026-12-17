package tn.isimm.promptpulse.dto;
public record QuotaResponse(Long engineerId,String engineerName,Long consumedTokens,Long monthlyLimit,
 Long remainingTokens,double usagePercentage,String status) {}
