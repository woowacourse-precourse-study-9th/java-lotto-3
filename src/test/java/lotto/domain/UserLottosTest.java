package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.generator.LottoNumberGenerator;
import lotto.domain.generator.NumberGenerator;
import lotto.exception.LottoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class UserLottosTest {

    @ParameterizedTest
    @MethodSource("올바른_값_목록")
    @DisplayName("로또 생성에 올바른 값이 들어오면 로또가 생성된다.")
    void 올바른_값이_들어오면_로또_생성(List<Integer> numbers) {
        NumberGenerator generator = () -> numbers;
        assertThatCode(() -> UserLottos.issue(1, generator)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @MethodSource("잘못된_값_목록")
    @DisplayName("로또 생성에 잘못된 값이 들어오면 예외가 발생한다.")
    void 잘못된_값이_들어오면_예외_발생(List<Integer> numbers) {
        NumberGenerator generator = () -> numbers;
        assertThatThrownBy(() -> UserLottos.issue(1, generator)).isInstanceOf(LottoException.class);
    }

    /*@ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 5})
    @DisplayName("입력된 개수만큼 로또를 생성한다.")
    void 잘못된_값이_들어오면_예외_발생(int count) {
        UserLottos lottos = UserLottos.issue(count, new LottoNumberGenerator());
        assertThat(lottos.getLottoList().size()).isEqualTo(count);
    }*/

    static Stream<List<Integer>> 잘못된_값_목록() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5),
                List.of(4, 4, 6, 7, 8, 9),
                List.of(0, 15, 17, 32, 40, 45),
                List.of(46, 40, 30, 20, 10, 1),
                List.of(-2, 40, 30, 20, 10, 1)
        );
    }


    static Stream<List<Integer>> 올바른_값_목록() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(4, 5, 6, 7, 8, 9),
                List.of(12, 15, 17, 32, 40, 45),
                List.of(45, 40, 30, 20, 10, 1)
        );
    }

}
