package lotto.view;

import lotto.dto.LottoHistory;
import lotto.dto.LottoResult;
import lotto.model.LottoRankConverter;

import java.util.Map;

public class OutputView {
    public static void printError(String message){
        System.out.printf("[ERROR] %s\n", message);
    }

    public static void printLottoHistory(LottoHistory history){
        Map<Integer, Long> stat = history.stat();

        stat.entrySet().stream()
                .sorted()
                .forEach(entry->{
                    printLottoResultLine(entry.getKey(), entry.getValue());
                });
    }

    private static void printLottoResultLine(int rank, Long count){
        LottoResult result = LottoRankConverter.getLottoResult(rank);
        System.out.println(createOutputFormat(result, count));
    }

    private static String createOutputFormat(LottoResult result, Long count){
        StringBuilder stringBuilder = new StringBuilder(result.matchedCount());

        stringBuilder.append("개 일치");
        if(result.matchedWithBonusNumber()){
            stringBuilder.append(", 보너스 볼 일치");
        }
        stringBuilder.append("(")
                .append("상금")
                .append("원) - ")
                .append(count)
                .append("개\n");

        return stringBuilder.toString();
    }
}
