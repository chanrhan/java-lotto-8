package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.controller.LottoController;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import lotto.dto.LottoWinningNumber;
import lotto.model.InputReader;
import lotto.service.LottoService;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        LottoController lottoController = new LottoController();

        int amount = InputReader.readAmount();
        List<Lotto> lottoList = lottoController.buy(amount);

        LottoWinningNumber winningNumber = InputReader.readWinningNumbers();
        lottoController.check(lottoList, winningNumber);

        Console.close();
    }
}
