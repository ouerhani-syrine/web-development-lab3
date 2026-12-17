package tn.isimm.promptpulse.dto;
import jakarta.validation.constraints.*;
public record UsageRequest(@NotNull @Positive Long engineerId,@NotNull @Positive Long modelId,
 @NotNull @PositiveOrZero Long inputTokens,@NotNull @PositiveOrZero Long outputTokens,
 @NotBlank String purpose) {}
