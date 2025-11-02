package lotto.model;


import lotto.constant.LottoPrize;
import lotto.dto.LottoMatchInfo;
import lotto.dto.LottoResult;

import java.util.Map;

public class LottoRankConverter {
    private static final Map<Integer, LottoResult> prizeByRank = Map.of(
            1, new LottoResult(LottoPrize.RANK_1, 6, false),
            2, new LottoResult(LottoPrize.RANK_2, 5, true),
            3, new LottoResult(LottoPrize.RANK_3, 5, false),
            4, new LottoResult(LottoPrize.RANK_4, 4, false),
            5, new LottoResult(LottoPrize.RANK_5, 3, false)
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
