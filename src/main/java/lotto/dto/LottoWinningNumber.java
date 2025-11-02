package lotto.dto;

import lotto.domain.Lotto;

import java.util.List;

public record LottoWinningNumber(
        Lotto lotto,
        int bonusNumber
) {

}
