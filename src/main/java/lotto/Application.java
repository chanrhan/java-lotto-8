package lotto;

import domain.Lotto;
import dto.LottoResult;
import dto.LottoWinningNumber;
import model.InputReader;
import service.LottoService;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        int amount = InputReader.readAmount();

        LottoService lottoService = new LottoService();
        List<Lotto> lottoList = lottoService.buy(amount);

        LottoWinningNumber winningNumber = InputReader.readWinningNumbers();
        LottoResult result = lottoService.compare(lottoList, winningNumber);
    }
}
