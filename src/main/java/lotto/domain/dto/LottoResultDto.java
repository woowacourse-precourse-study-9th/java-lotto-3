package lotto.domain.dto;

import java.util.EnumMap;
import lotto.domain.LottoRank;

public record LottoResultDto(EnumMap<LottoRank, Integer> rankMap, double returnRate) {
}
