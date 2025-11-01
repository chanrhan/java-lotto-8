package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import lotto.dto.LottoWinningNumber;
import lotto.model.LottoComparer;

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

    public List<LottoResult> getResult(List<Lotto> lottoList, LottoWinningNumber winningNumber){
        LottoComparer lottoComparer = new LottoComparer(winningNumber);

        return lottoList.stream()
                .map(lottoComparer::compare)
                .collect(Collectors.toList());
    }

}
