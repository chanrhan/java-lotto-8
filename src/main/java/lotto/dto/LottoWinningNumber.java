package lotto.dto;

import java.util.List;

public record LottoWinningNumber(
        List<Integer> numbers,
        int bonusNumber
) {

}
