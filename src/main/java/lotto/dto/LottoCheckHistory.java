package lotto.dto;

import lotto.model.LottoRankConverter;

import java.util.*;


public class LottoCheckHistory {
    private final List<Integer> ranks;

    public LottoCheckHistory(List<Integer> ranks){
        this.ranks = ranks;
    }

    public List<Integer> countGroupByRank(){
        List<Integer> stat = new ArrayList<>(List.of(0, 0, 0, 0, 0));
        ranks.forEach(rank->{
            stat.add(rank-1, stat.get(rank-1)+1);
        });
        return stat;
    }

    public int getTotalRevenue(){
        int sum=0;
        for(Integer rank : ranks){
            sum += LottoRankConverter.getLottoResult(rank).prize();
        }
        return sum;
    }
}
