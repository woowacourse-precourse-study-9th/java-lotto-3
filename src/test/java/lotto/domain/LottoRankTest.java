package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class LottoRankTest {
    @ParameterizedTest
    @CsvSource({"6,false,FIRST", "5,true,SECOND", "5,false,THIRD",
            "4,false,FOURTH", "3,false,FIFTH", "2,false,NONE", "0,true,NONE"})
    void 일치_개수와_보너스로_등수를_정한다(int count, boolean bonus, LottoRank expected) {
        assertThat(LottoRank.match(count, bonus)).isEqualTo(expected);
    }
}
