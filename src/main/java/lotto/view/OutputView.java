package lotto.view;

import lotto.domain.Lotto;
import lotto.dto.LottoCheckHistory;
import lotto.dto.LottoResult;
import lotto.dto.PurchaseHistory;
import lotto.model.Calculator;
import lotto.model.LottoRankConverter;

import java.util.List;

public class OutputView {
    public static void printError(String message) {
        System.out.printf("[ERROR] %s\n", message);
    }

    public static void printLottoPurchaseHistory(List<Lotto> lottoList) {
        System.out.printf("%d개를 구매했습니다.\n", lottoList.size());
        lottoList.forEach(OutputView::printLotto);
    }

    private static void printLotto(Lotto lotto) {
        System.out.println(lotto.toString());
    }

    public static void printTotalStatus(PurchaseHistory purchaseHistory, LottoCheckHistory checkHistory) {
        List<Integer> stats = checkHistory.countGroupByRank();

        System.out.println("당첨 통계");
        System.out.println("---");
        for (int i = 4; i >= 0; --i) {
            printLottoResultLine(i + 1, stats.get(i));
        }
        int totalRevenue = checkHistory.getTotalRevenue();
        int purchaseAmount = purchaseHistory.amount();
        System.out.printf("총 수익률은 %s입니다.\n", Calculator.toPercentFormat(totalRevenue, purchaseAmount, 1));
    }

    private static void printLottoResultLine(int rank, int count) {
        LottoResult result = LottoRankConverter.getLottoResult(rank);
        System.out.println(createOutputFormat(result, count));
    }

    private static String createOutputFormat(LottoResult result, int count) {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(result.matchedCount())
                .append("개 일치");
        if (result.matchedWithBonusNumber()) {
            stringBuilder.append(", 보너스 볼 일치");
        }
        stringBuilder.append("(")
                .append(String.format("%,d", result.prize()))
                .append("원) - ")
                .append(count)
                .append("개");

        return stringBuilder.toString();
    }
}
