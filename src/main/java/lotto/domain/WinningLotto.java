package lotto.domain;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class WinningLotto {
    private final Lotto lotto;
    private final int bonusNumber;

    private WinningLotto(Lotto lotto, int bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public WinningLotto from(Lotto lotto, int bonusNumber){
        Lotto.validateNumberInRange(bonusNumber);
        validateBonusNumber(lotto, bonusNumber);

        return new WinningLotto(lotto, bonusNumber);
    }

    private static void validateBonusNumber(Lotto lotto, int bonusNumber){
        if(lotto.isContain(bonusNumber)){
            throw new LottoException(LottoErrorMessage.LOTTO_BONUS_NUMBER_DUPLICATE);
        }
    }
}
