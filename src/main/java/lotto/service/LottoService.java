package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.dto.LottoWinningNumber;
import lotto.model.LottoChecker;

import java.util.List;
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

    public List<Integer> getResult(List<Lotto> lottoList, LottoWinningNumber winningNumber){
        LottoChecker lottoChecker = new LottoChecker(winningNumber);

        return lottoList.stream()
                .map(lottoChecker::check)
                .collect(Collectors.toList());
    }

}
