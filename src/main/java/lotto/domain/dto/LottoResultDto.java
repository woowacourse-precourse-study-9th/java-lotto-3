package lotto.domain.dto;

import java.util.Map;
import lotto.domain.LottoRank;

public record LottoResultDto(Map<LottoRank, Integer> rankMap, double returnRate) {
}
