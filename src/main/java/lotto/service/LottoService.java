package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoCheckHistory;
import lotto.dto.LottoWinningNumber;
import lotto.model.LottoChecker;
import lotto.model.LottoRankConverter;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LottoService {
    private final static int LOTTO_PRICE = 1000;

    public int getLottoCountForAmount(int amount){
        return amount / LOTTO_PRICE;
    }

    public Lotto generate(){
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(randomNumbers);
    }

    public LottoCheckHistory check(List<Lotto> lottoList, LottoWinningNumber winningNumber){
        LottoChecker lottoChecker = new LottoChecker(winningNumber);

        List<Integer> ranks = lottoList.stream()
                .map(lotto->LottoRankConverter.getRank(lottoChecker.check(lotto)))
                .filter(rank->!Objects.isNull(rank))
                .collect(Collectors.toList());

        return new LottoCheckHistory(ranks);
    }

}
