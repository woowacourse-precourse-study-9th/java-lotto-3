package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoTest {

    @Test
    @DisplayName("중복 없는 1~45 사이의 숫자 6개면 생성된다")
    void 정상_번호로_생성한다() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("경계값 1과 45는 허용한다")
    void 범위_경계값은_허용한다() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 43, 44, 45)))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @MethodSource("잘못된_개수")
    @DisplayName("번호가 6개가 아니면 예외가 발생한다")
    void 개수가_6개가_아니면_예외가_발생한다(List<Integer> numbers) {
        assertInvalid(numbers, LottoErrorMessage.LOTTO_NUMBER_OUT_OF_SIZE);
    }

    @ParameterizedTest
    @MethodSource("범위를_벗어난_번호")
    @DisplayName("1~45를 벗어난 번호가 있으면 예외가 발생한다")
    void 범위를_벗어나면_예외가_발생한다(List<Integer> numbers) {
        assertInvalid(numbers, LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE);
    }

    @Test
    @DisplayName("중복된 번호가 있으면 개수 오류가 아니라 중복 오류가 발생한다")
    void 중복된_번호가_있으면_예외가_발생한다() {
        assertInvalid(List.of(1, 2, 3, 4, 5, 5), LottoErrorMessage.LOTTO_NUMBER_DUPLICATE);
    }

    private void assertInvalid(List<Integer> numbers, LottoErrorMessage message) {
        assertThatThrownBy(() -> Lotto.from(numbers))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining(message.getErrorMessage());
    }

    static Stream<Arguments> 잘못된_개수() {
        return Stream.of(
                Arguments.of(List.of()),
                Arguments.of(List.of(1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6, 7))
        );
    }

    static Stream<Arguments> 범위를_벗어난_번호() {
        return Stream.of(
                Arguments.of(List.of(0, 1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 46)),
                Arguments.of(List.of(-1, 1, 2, 3, 4, 5))
        );
    }
}