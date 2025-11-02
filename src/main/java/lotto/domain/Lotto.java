package lotto.domain;

import lotto.dto.LottoMatchInfo;
import org.assertj.core.util.Strings;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public LottoMatchInfo compare(List<Integer> winningNumbers, Integer bonusNumber){
        return new LottoMatchInfo(getMatchedCount(winningNumbers), isMatchedWithBonusNumber(bonusNumber));
    }

    @Override
    public String toString(){
        return String.format("[%s]", numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")));
    }

    private int getMatchedCount(List<Integer> winningNumbers){
        return (int) numbers.stream()
                .filter(number->winningNumbers.stream()
                        .anyMatch(number::equals)
                )
                .count();
    }

    private boolean isMatchedWithBonusNumber(Integer bonusNumber){
        return numbers.stream()
                .anyMatch(bonusNumber::equals);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }
}
