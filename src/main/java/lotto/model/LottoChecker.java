package lotto.model;

import lotto.domain.Lotto;
import lotto.dto.LottoMatchInfo;
import lotto.dto.LottoWinningNumber;

import java.util.List;

public class LottoChecker {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoChecker(LottoWinningNumber winningNumber){
        this(winningNumber.numbers(), winningNumber.bonusNumber());
    }

    public LottoChecker(List<Integer> winningNumbers, int bonusNumber){
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public LottoMatchInfo check(Lotto lotto){
        return lotto.compare(winningNumbers, bonusNumber);
    }
}
