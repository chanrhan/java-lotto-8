package service;

import domain.Lotto;
import dto.LottoResult;
import dto.LottoWinningNumber;
import model.LottoGenerator;
import model.OutputWriter;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    public List<Lotto> buy(int amount){
        int lottoCount = amount / 1000;
        List<Lotto> lottoList = new ArrayList<>();

        for(int i=0;i<lottoCount;++i){
            lottoList.add(LottoGenerator.generate());
        }
        OutputWriter.printLottoRecipe(lottoList);

        return lottoList;
    }

    public LottoResult compare(List<Lotto> lottoList, LottoWinningNumber winningNumber){
        return null;
    }

}
