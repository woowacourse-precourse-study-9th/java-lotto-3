package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoPurchaseAmountTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 999, 1001, 1500, -1000})
    void 천원_단위가_아니거나_천원_미만이면_예외가_발생한다(int money) {
        assertThatThrownBy(() -> LottoPurchaseAmount.from(money))
                .isInstanceOf(LottoException.class)
                .hasMessage(LottoErrorMessage.INPUT_MONEY_FAIL_VALIDATE.getErrorMessage());
    }

    @ParameterizedTest
    @CsvSource({"1000, 1", "8000, 8", "14000, 14"})
    void 금액만큼_로또_장수를_계산한다(int money, int expected) {
        assertThat(LottoPurchaseAmount.from(money).getLottoCount()).isEqualTo(expected);
    }
}