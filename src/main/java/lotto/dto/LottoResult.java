package lotto.dto;

public record LottoResult(
        int rank,
        int matchedCount,
        int prize
) {
}
