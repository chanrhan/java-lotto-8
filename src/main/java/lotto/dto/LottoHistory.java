package lotto.dto;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


public class LottoHistory {
    private final List<Integer> ranks;

    public LottoHistory(List<Integer> ranks){
        this.ranks = ranks;
    }

    public Map<Integer, Long> stat(){
        return ranks.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
}
