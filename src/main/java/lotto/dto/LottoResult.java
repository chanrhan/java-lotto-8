package lotto.dto;

public record LottoResult(
        int matchedCount,
        boolean isMatchedWithBonusNumber
) {
}
