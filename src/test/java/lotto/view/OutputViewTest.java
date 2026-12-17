package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class OutputViewTest {

    @ParameterizedTest
    @CsvSource({
            "57.34245, 총 수익률은 57.3%입니다.",
            "62.25,    총 수익률은 62.3%입니다.",
            "0,        총 수익률은 0.0%입니다.",
            "100,      총 수익률은 100.0%입니다."
    })
    void 수익률은_소수점_둘째_자리에서_반올림해_첫째_자리까지_출력한다(double rate, String expected) {
        assertThat(OutputMessage.PRINT_RETURN_RATE.format(rate)).isEqualTo(expected);
    }
}
