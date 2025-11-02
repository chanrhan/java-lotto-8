package lotto.model;


import lotto.dto.LottoMatchInfo;
import lotto.dto.LottoResult;

import java.util.Map;


public class LottoRankConverter {
    private static final Map<Integer, LottoResult> prizeByRank = Map.of(
            1, new LottoResult(2000000000, 6, false),
            2, new LottoResult(30000000, 5, true),
            3, new LottoResult(1500000, 5, false),
            4, new LottoResult(50000, 4, false),
            5, new LottoResult(5000, 3, false)
    );

    public static LottoResult getLottoResult(int rank){
        return prizeByRank.get(rank);
    }

    public static Integer getRank(LottoMatchInfo lottoMatchInfo){
        if(lottoMatchInfo.matchedCount() < 3){
            return null;
        }
        if(lottoMatchInfo.matchedCount() == 6){
            return 1;
        }
        if(lottoMatchInfo.matchedCount() == 5 && lottoMatchInfo.matchedWithBonusNumber()){
            return 2;
        }
        return 8 - lottoMatchInfo.matchedCount();
    }
}
