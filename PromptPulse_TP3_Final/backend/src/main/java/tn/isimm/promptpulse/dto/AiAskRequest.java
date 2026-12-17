package tn.isimm.promptpulse.dto;
import jakarta.validation.constraints.NotBlank;
public record AiAskRequest(@NotBlank String question,@NotBlank String conversationId) {}
