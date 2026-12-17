package com.braintwinx.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

public record LongitudinalObservationRequest(
        @NotBlank String segmentationPublicId,
        @NotNull @Pattern(regexp = KEY_PATTERN) String studyKey,
        @NotNull @Pattern(regexp = KEY_PATTERN) String referenceGridKey,
        @NotNull @DecimalMin("0.000001") @Digits(integer = 6, fraction = 6) BigDecimal rowSpacingMm,
        @NotNull @DecimalMin("0.000001") @Digits(integer = 6, fraction = 6) BigDecimal columnSpacingMm,
        @AssertTrue boolean sameLesionOnRegisteredPlane
) {
    public static final String KEY_PATTERN = "[A-Za-z0-9][A-Za-z0-9._-]{0,63}";
}
