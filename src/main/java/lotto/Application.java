package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.controller.LottoController;
import lotto.domain.Lotto;
import lotto.dto.LottoWinningNumber;
import lotto.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        LottoController lottoController = new LottoController();

        int amount = InputView.readAmount();
        List<Lotto> lottoList = lottoController.buy(amount);

        LottoWinningNumber winningNumber = InputView.readWinningNumbers();
        lottoController.check(lottoList, winningNumber);

        Console.close();
    }
}
