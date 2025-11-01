package lotto.model;

import lotto.domain.Lotto;
import lotto.dto.LottoWinningNumber;

import java.util.List;

public class LottoComparer {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoComparer(LottoWinningNumber winningNumber){
        this(winningNumber.numbers(), winningNumber.bonusNumber());
    }

    public LottoComparer(List<Integer> winningNumbers, int bonusNumber){
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Integer compare(Lotto lotto){
        return LottoRankConverter.convertToRank(lotto.compare(winningNumbers, bonusNumber));
    }
}
