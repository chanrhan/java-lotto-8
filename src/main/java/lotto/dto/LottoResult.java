package lotto.dto;

import java.util.Map;

public record LottoResult (
    int prize,
    int matchedCount,
    boolean matchedWithBonusNumber
) {

}