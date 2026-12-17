package lotto.domain;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.domain.dto.LottoResultDto;

public class LottoResult {
    private final double returnRate;
    private final EnumMap<LottoRank, Integer> rankCounts = new EnumMap<>(LottoRank.class);

    private LottoResult(List<LottoRank> rankList, LottoPurchaseAmount purchaseAmount) {
        long income = 0;
        for (LottoRank lottoRank : rankList) {
            rankCounts.put(lottoRank, rankCounts.getOrDefault(lottoRank, 0) + 1);
            income += lottoRank.getWinningAmount();
        }

        returnRate = ((double) income / purchaseAmount.getuserMoney()) * 100;
    }

    public static LottoResult of(List<LottoRank> rankList, LottoPurchaseAmount purchaseAmount){
        return new LottoResult(rankList, purchaseAmount);
    }

    public LottoResultDto getLottoResultDto(){
        return new LottoResultDto(rankCounts, returnRate);
    }
}
