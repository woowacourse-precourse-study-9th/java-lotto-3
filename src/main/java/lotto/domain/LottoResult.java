package lotto.domain;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.dto.LottoResultDto;

public class LottoResult {
    private final double returnRate;
    private final EnumMap<LottoRank, Integer> rankCounts = new EnumMap<>(LottoRank.class);

    private LottoResult(List<LottoRank> ranks, LottoPurchaseAmount purchaseAmount) {
        rankCountInit();
        countRanks(ranks);
        this.returnRate = calculateReturnRate(ranks, purchaseAmount);
    }

    public static LottoResult of(List<LottoRank> rankList, LottoPurchaseAmount purchaseAmount) {
        return new LottoResult(rankList, purchaseAmount);
    }

    public LottoResultDto getLottoResultDto() {
        return new LottoResultDto(Collections.unmodifiableMap(rankCounts), returnRate);
    }

    private void rankCountInit() {
        Arrays.stream(LottoRank.values())
                .filter(rank -> rank != LottoRank.NONE)
                .forEach(rank -> rankCounts.put(rank, 0));
    }

    private void countRanks(List<LottoRank> ranks) {
        for (LottoRank rank : ranks) {
            rankCounts.computeIfPresent(rank, (key, count) -> count + 1);
        }
    }

    private double calculateReturnRate(List<LottoRank> ranks, LottoPurchaseAmount purchaseAmount) {
        long income = ranks.stream()
                .mapToLong(LottoRank::getWinningAmount)
                .sum();

        return (double) income / purchaseAmount.getuserMoney() * 100;
    }
}
