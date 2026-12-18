package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoResultTest {
    @Test
    void 수익률을_계산한다() {
        LottoResult result = LottoResult.of(
                List.of(LottoRank.FIFTH, LottoRank.NONE, LottoRank.NONE, LottoRank.NONE,
                        LottoRank.NONE, LottoRank.NONE, LottoRank.NONE, LottoRank.NONE),
                LottoPurchaseAmount.from(8000));

        assertThat(result.getLottoResultDto().returnRate()).isEqualTo(62.5);
    }

    @Test
    void 당첨이_없으면_모든_등수가_0개다() {
        LottoResult result = LottoResult.of(List.of(LottoRank.NONE), LottoPurchaseAmount.from(1000));

        assertThat(result.getLottoResultDto().rankMap().values()).containsOnly(0);
    }
}
