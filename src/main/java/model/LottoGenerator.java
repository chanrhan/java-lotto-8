package model;

import camp.nextstep.edu.missionutils.Randoms;
import domain.Lotto;

import java.util.List;

public class LottoGenerator {
    public static Lotto generate(){
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(randomNumbers);
    }
}
