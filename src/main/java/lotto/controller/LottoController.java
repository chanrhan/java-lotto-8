package lotto.controller;

import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import lotto.dto.LottoWinningNumber;
import lotto.model.OutputWriter;
import lotto.service.LottoService;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(){
        this(new LottoService());
    }

    public LottoController(LottoService lottoService){
        this.lottoService = lottoService;
    }

    public List<Lotto> buy(int amount){
        int lottoCount = lottoService.getLottoCountForAmount(amount);
        List<Lotto> lottoList = new ArrayList<>();

        for(int i=0;i<lottoCount;++i){
            lottoList.add(lottoService.generate());
        }
        return lottoList;
    }

    public void check(List<Lotto> lottoList, LottoWinningNumber winningNumber){
        List<LottoResult> results = lottoService.getResult(lottoList, winningNumber);

        OutputWriter.printLottoHistory(results);
    }
}
