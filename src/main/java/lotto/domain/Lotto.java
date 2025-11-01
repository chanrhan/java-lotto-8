package lotto.domain;

import lotto.dto.LottoResult;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public LottoResult compare(List<Integer> winningNumbers, Integer bonusNumber){
        return new LottoResult(getMatchedCount(winningNumbers), isMatchedWithBonusNumber(bonusNumber));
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
