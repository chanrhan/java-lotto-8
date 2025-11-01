package lotto.model;

import lotto.dto.LottoResult;

import java.util.List;

public class OutputWriter {
    public static void printError(String message){
        System.out.printf("[ERROR] %s\n", message);
    }

    public static void printLottoHistory(List<LottoResult> results){

    }
}
