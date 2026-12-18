package lotto.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.Lotto;

public class LottoNumberGenerator implements NumberGenerator{
    public LottoNumberGenerator() {
    }

    @Override
    public  List<Integer> generate(){
        return Randoms.pickUniqueNumbersInRange(Lotto.LOTTO_MIN_NUMBER, Lotto.LOTTO_MAX_NUMBER, Lotto.LOTTO_SIZE);
    }
}
