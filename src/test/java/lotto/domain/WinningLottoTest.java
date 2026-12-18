package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningLottoTest {
    private final Lotto winning = Lotto.from(List.of(1, 2, 3, 4, 5, 6));
    private final WinningLotto winningLotto = WinningLotto.from(winning, 7);

    @Test
    void 보너스_번호가_당첨_번호와_겹치면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningLotto.from(winning, 6))
                .isInstanceOf(LottoException.class)
                .hasMessage(LottoErrorMessage.LOTTO_BONUS_NUMBER_DUPLICATE.getErrorMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46, -1})
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다(int bonus) {
        assertThatThrownBy(() -> WinningLotto.from(winning, bonus))
                .isInstanceOf(LottoException.class)
                .hasMessage(LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE.getErrorMessage());
    }

    @Test
    void 여섯개가_일치하면_1등이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 3, 4, 5, 6)))).isEqualTo(LottoRank.FIRST);
    }

    @Test
    void 다섯개와_보너스_번호가_일치하면_2등이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 3, 4, 5, 7)))).isEqualTo(LottoRank.SECOND);
    }

    @Test
    void 다섯개는_3등이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 3, 4, 5, 8)))).isEqualTo(LottoRank.THIRD);
    }

    @Test
    void 네개가_일치하면_보너스가_맞아도_4등이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 3, 4, 7, 8)))).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    void 세개는_5등이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 3, 10, 11, 12)))).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    void 두개_이하는_none이다() {
        assertThat(winningLotto.match(Lotto.from(List.of(1, 2, 10, 11, 12, 13)))).isEqualTo(LottoRank.NONE);
    }
}