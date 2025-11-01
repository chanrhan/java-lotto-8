package lotto.domain;

import lotto.dto.LottoWinningNumber;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public int getMatchedNumberCount(LottoWinningNumber winningNumber){
        return (int) numbers.stream()
                .filter(number->winningNumber.numbers()
                        .stream()
                        .anyMatch(number::equals)
                )
                .count();
    }

    public boolean isMatchedWithBonusNumber(Integer bonusNumber){
        return numbers.stream()
                .anyMatch(bonusNumber::equals);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }
}
